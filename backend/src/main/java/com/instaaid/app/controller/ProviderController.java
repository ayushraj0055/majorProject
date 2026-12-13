package com.instaaid.app.controller;

import com.instaaid.app.dto.ApiResponse;
import com.instaaid.app.dto.BookingRequest;
import com.instaaid.app.dto.ProviderMatchRequest;
import com.instaaid.app.dto.ProviderMatchResponse;
import com.instaaid.app.entity.Booking;
import com.instaaid.app.entity.User;
import com.instaaid.app.repository.UserRepository;
import com.instaaid.app.service.BookingService;
import com.instaaid.app.service.ProviderMatchingService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ProviderController {

    private final ProviderMatchingService providerMatchingService;
    private final BookingService bookingService;
    private final UserRepository userRepository;

    public ProviderController(ProviderMatchingService providerMatchingService,
                             BookingService bookingService,
                             UserRepository userRepository) {
        this.providerMatchingService = providerMatchingService;
        this.bookingService = bookingService;
        this.userRepository = userRepository;
    }

    @PostMapping("/matching/search")
    public ResponseEntity<ApiResponse<List<ProviderMatchResponse>>> findMatches(@RequestBody ProviderMatchRequest request) {
        List<ProviderMatchResponse> matches = providerMatchingService.findMatches(request);
        return ResponseEntity.ok(ApiResponse.success("Providers matched successfully", matches));
    }

    @PostMapping("/patient/bookings")
    @PreAuthorize("hasAnyRole('PATIENT','ADMIN')")
    public ResponseEntity<ApiResponse<Booking>> createBooking(@RequestBody BookingRequest request, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).body(ApiResponse.error("Authentication required"));
        }
        Long patientId = resolveCurrentUserId(authentication);
        Booking booking = bookingService.createBooking(patientId, request);
        return ResponseEntity.ok(ApiResponse.success("Booking created successfully", booking));
    }

    @GetMapping("/patient/bookings")
    @PreAuthorize("hasAnyRole('PATIENT','ADMIN')")
    public ResponseEntity<ApiResponse<List<Booking>>> getPatientBookings(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).body(ApiResponse.error("Authentication required"));
        }
        Long patientId = resolveCurrentUserId(authentication);
        return ResponseEntity.ok(ApiResponse.success("Patient bookings fetched", bookingService.getBookingsForPatient(patientId)));
    }

    @GetMapping({"/doctor/bookings", "/nurse/bookings"})
    @PreAuthorize("hasAnyRole('DOCTOR','NURSE','ADMIN')")
    public ResponseEntity<ApiResponse<List<Booking>>> getProviderBookings(Authentication authentication) {
        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new IllegalArgumentException("Authenticated provider not found"));
        Long providerId = providerMatchingService.getProviderIdForUser(user.getId());
        return ResponseEntity.ok(ApiResponse.success("Provider bookings fetched", bookingService.getBookingsForProvider(providerId)));
    }

    private Long resolveCurrentUserId(Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Authenticated user not found: " + email));
        return user.getId();
    }
}
