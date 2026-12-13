package com.instaaid.app;

import com.instaaid.app.dto.ProviderMatchRequest;
import com.instaaid.app.dto.ProviderMatchResponse;
import com.instaaid.app.entity.ProviderProfile;
import com.instaaid.app.entity.ProviderServiceArea;
import com.instaaid.app.entity.User;
import com.instaaid.app.repository.ProviderProfileRepository;
import com.instaaid.app.repository.ProviderServiceAreaRepository;
import com.instaaid.app.service.ProviderMatchingService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProviderMatchingServiceTest {

    @Mock
    private ProviderProfileRepository providerProfileRepository;

    @Mock
    private ProviderServiceAreaRepository providerServiceAreaRepository;

    @InjectMocks
    private ProviderMatchingService providerMatchingService;

    @Test
    void shouldReturnNearbyVerifiedProvidersSortedByDistanceAndRating() {
        User doctorA = new User();
        doctorA.setId(1L);
        doctorA.setFullName("Dr. Aisha Rahman");
        doctorA.setRole(User.Role.DOCTOR);

        User doctorB = new User();
        doctorB.setId(2L);
        doctorB.setFullName("Dr. Hasan Ali");
        doctorB.setRole(User.Role.DOCTOR);

        ProviderProfile closeProvider = new ProviderProfile();
        closeProvider.setId(1L);
        closeProvider.setUser(doctorA);
        closeProvider.setServiceType("DOCTOR");
        closeProvider.setSpecialization("Cardiology");
        closeProvider.setAvailable(true);
        closeProvider.setVerified(true);
        closeProvider.setRating(4.9);
        closeProvider.setHourlyRate(120.0);
        closeProvider.setServiceRadiusKm(12.0);
        closeProvider.setClinicLatitude(24.8607);
        closeProvider.setClinicLongitude(67.0011);

        ProviderProfile farProvider = new ProviderProfile();
        farProvider.setId(2L);
        farProvider.setUser(doctorB);
        farProvider.setServiceType("DOCTOR");
        farProvider.setSpecialization("Internal Medicine");
        farProvider.setAvailable(true);
        farProvider.setVerified(true);
        farProvider.setRating(4.7);
        farProvider.setHourlyRate(100.0);
        farProvider.setServiceRadiusKm(8.0);
        farProvider.setClinicLatitude(24.9300);
        farProvider.setClinicLongitude(67.0800);

        when(providerProfileRepository.findByServiceTypeAndIsAvailableTrue("DOCTOR"))
                .thenReturn(List.of(closeProvider, farProvider));

        ProviderMatchRequest request = new ProviderMatchRequest();
        request.setServiceType("DOCTOR");
        request.setCity("Karachi");
        request.setPatientLatitude(24.8660);
        request.setPatientLongitude(66.9900);

        List<ProviderMatchResponse> matches = providerMatchingService.findMatches(request);

        assertNotNull(matches);
        assertEquals(2, matches.size());
        assertEquals("Dr. Aisha Rahman", matches.get(0).getProviderName());
        assertTrue(matches.get(0).getDistanceKm() >= 0.0);
    }
}
