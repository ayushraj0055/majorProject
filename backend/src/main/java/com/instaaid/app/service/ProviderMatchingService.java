package com.instaaid.app.service;

import com.instaaid.app.dto.ProviderMatchRequest;
import com.instaaid.app.dto.ProviderMatchResponse;
import com.instaaid.app.entity.ProviderProfile;
import com.instaaid.app.entity.ProviderServiceArea;
import com.instaaid.app.repository.ProviderProfileRepository;
import com.instaaid.app.repository.ProviderServiceAreaRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class ProviderMatchingService {

    private final ProviderProfileRepository providerProfileRepository;
    private final ProviderServiceAreaRepository providerServiceAreaRepository;

    public ProviderMatchingService(ProviderProfileRepository providerProfileRepository,
                                  ProviderServiceAreaRepository providerServiceAreaRepository) {
        this.providerProfileRepository = providerProfileRepository;
        this.providerServiceAreaRepository = providerServiceAreaRepository;
    }

    public List<ProviderMatchResponse> findMatches(ProviderMatchRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Match request is required");
        }

        String serviceType = request.getServiceType() == null ? "" : request.getServiceType().trim().toUpperCase();
        String specialization = request.getSpecialization() == null ? "" : request.getSpecialization().trim();
        if (serviceType.isBlank()) {
            throw new IllegalArgumentException("Service type is required");
        }

        List<ProviderProfile> providers = providerProfileRepository.findByServiceTypeAndIsAvailableTrue(serviceType);
        List<ProviderMatchResponse> matches = new ArrayList<>();

        for (ProviderProfile provider : providers) {
            if (provider == null || provider.getUser() == null) {
                continue;
            }
            if (!provider.isVerified()) {
                continue;
            }

            if (!specialization.isBlank() && provider.getSpecialization() != null
                    && !provider.getSpecialization().toLowerCase().contains(specialization.toLowerCase())) {
                continue;
            }

            Double distanceKm = calculateDistanceKm(request.getPatientLatitude(), request.getPatientLongitude(),
                    provider.getClinicLatitude(), provider.getClinicLongitude());

            Double serviceRadiusKm = provider.getServiceRadiusKm() != null ? provider.getServiceRadiusKm() : 25.0;
            if (distanceKm > serviceRadiusKm && request.getMaxDistanceKm() != null && distanceKm > request.getMaxDistanceKm()) {
                continue;
            }

            Double ratingScore = provider.getRating() == null ? 0.0 : provider.getRating();
            Double availabilityBonus = provider.isAvailable() ? 1.0 : 0.0;
            Double distanceScore = Math.max(0, 100 - (distanceKm * 4));
            Double matchScore = (ratingScore * 20) + distanceScore + (availabilityBonus * 10);

                String explanation = distanceKm == 0.0
                    ? String.format("%s is verified, rated %.1f/5, and covers %s service requests.",
                    provider.getUser().getFullName(), ratingScore, serviceType.toLowerCase())
                    : String.format("%s is %.1f km away, rated %.1f/5, and covers %s service requests.",
                    provider.getUser().getFullName(), distanceKm, ratingScore, serviceType.toLowerCase());

            matches.add(new ProviderMatchResponse(
                    provider.getId(),
                    provider.getUser().getFullName(),
                    provider.getServiceType(),
                    provider.getSpecialization(),
                    ratingScore,
                    provider.getHourlyRate(),
                    distanceKm,
                    serviceRadiusKm,
                    provider.getClinicAddress(),
                    provider.isVerified(),
                    provider.isAvailable(),
                    matchScore,
                    explanation
            ));
        }

        matches.sort(Comparator.comparingDouble(ProviderMatchResponse::getMatchScore).reversed()
                .thenComparingDouble(ProviderMatchResponse::getDistanceKm));
        return matches;
    }

    public List<ProviderServiceArea> getServiceAreasForProvider(Long providerId) {
        return providerServiceAreaRepository.findByProviderId(providerId);
    }

    public Long getProviderIdForUser(Long userId) {
        return providerProfileRepository.findByUserId(userId)
                .orElseThrow(() -> new IllegalArgumentException("Provider profile not found"))
                .getId();
    }

    private Double calculateDistanceKm(Double lat1, Double lon1, Double lat2, Double lon2) {
        if (lat1 == null || lon1 == null || lat2 == null || lon2 == null) {
            return 0.0;
        }

        final int earthRadiusKm = 6371;
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return Math.round((earthRadiusKm * c) * 10.0) / 10.0;
    }
}
