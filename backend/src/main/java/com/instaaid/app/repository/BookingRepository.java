package com.instaaid.app.repository;

import com.instaaid.app.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByPatientId(Long patientId);

    List<Booking> findByProviderId(Long providerId);

    Optional<Booking> findByBookingReference(String bookingReference);
}
