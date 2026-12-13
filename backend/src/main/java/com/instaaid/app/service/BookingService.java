package com.instaaid.app.service;

import com.instaaid.app.dto.BookingRequest;
import com.instaaid.app.entity.Booking;
import com.instaaid.app.entity.ProviderProfile;
import com.instaaid.app.entity.User;
import com.instaaid.app.repository.BookingRepository;
import com.instaaid.app.repository.ProviderProfileRepository;
import com.instaaid.app.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final ProviderProfileRepository providerProfileRepository;

    public BookingService(BookingRepository bookingRepository,
                          UserRepository userRepository,
                          ProviderProfileRepository providerProfileRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.providerProfileRepository = providerProfileRepository;
    }

    @Transactional
    public Booking createBooking(Long patientId, BookingRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Booking request is required");
        }
        if (request.getProviderId() == null) {
            throw new IllegalArgumentException("Provider ID is required");
        }
        if (request.getScheduledDate() == null || request.getScheduledTime() == null) {
            throw new IllegalArgumentException("Scheduled date and time are required");
        }

        User patient = userRepository.findById(Objects.requireNonNull(patientId))
                .orElseThrow(() -> new IllegalArgumentException("Patient not found"));
        ProviderProfile provider = providerProfileRepository.findById(Objects.requireNonNull(request.getProviderId()))
                .orElseThrow(() -> new IllegalArgumentException("Provider not found"));

        if (!provider.isAvailable()) {
            throw new IllegalArgumentException("Selected provider is currently unavailable");
        }

        String bookingReference = "IA-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        Booking booking = Booking.builder()
                .bookingReference(bookingReference)
                .patient(patient)
                .provider(provider)
                .serviceType(request.getServiceType() != null ? request.getServiceType() : provider.getServiceType())
                .serviceName(request.getServiceName() != null ? request.getServiceName() : provider.getSpecialization())
                .scheduledDate(request.getScheduledDate())
                .scheduledTime(request.getScheduledTime())
                .durationHours(request.getDurationHours() != null ? request.getDurationHours() : 1.0)
                .status(Booking.Status.CONFIRMED)
                .notes(request.getNotes())
                .totalFee(request.getTotalFee() != null ? request.getTotalFee() : provider.getHourlyRate())
                .patientAddress(request.getPatientAddress() != null ? request.getPatientAddress() : patient.getAddress())
                .patientLatitude(request.getPatientLatitude() != null ? request.getPatientLatitude() : patient.getLatitude())
                .patientLongitude(request.getPatientLongitude() != null ? request.getPatientLongitude() : patient.getLongitude())
                .build();

        return Objects.requireNonNull(bookingRepository.save(booking));
    }

    @Transactional(readOnly = true)
    public List<Booking> getBookingsForPatient(Long patientId) {
        return bookingRepository.findByPatientId(patientId);
    }

    @Transactional(readOnly = true)
    public List<Booking> getBookingsForProvider(Long providerId) {
        return bookingRepository.findByProviderId(providerId);
    }
}
