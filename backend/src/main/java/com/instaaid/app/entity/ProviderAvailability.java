package com.instaaid.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "provider_availabilities")
public class ProviderAvailability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id", nullable = false)
    @JsonIgnore
    private ProviderProfile provider;

    @Column(length = 20)
    private String dayOfWeek; // MONDAY, TUESDAY, etc.

    @Column(nullable = false)
    private LocalTime startTime;

    @Column(nullable = false)
    private LocalTime endTime;

    private LocalDate specificDate;

    private boolean isBooked = false;

    private boolean isActive = true;

    public ProviderAvailability() {}

    public ProviderAvailability(Long id, ProviderProfile provider, String dayOfWeek,
                                LocalTime startTime, LocalTime endTime, LocalDate specificDate,
                                boolean isBooked, boolean isActive) {
        this.id = id;
        this.provider = provider;
        this.dayOfWeek = dayOfWeek;
        this.startTime = startTime;
        this.endTime = endTime;
        this.specificDate = specificDate;
        this.isBooked = isBooked;
        this.isActive = isActive;
    }

    public static ProviderAvailabilityBuilder builder() {
        return new ProviderAvailabilityBuilder();
    }

    public static class ProviderAvailabilityBuilder {
        private Long id;
        private ProviderProfile provider;
        private String dayOfWeek;
        private LocalTime startTime;
        private LocalTime endTime;
        private LocalDate specificDate;
        private boolean isBooked = false;
        private boolean isActive = true;

        ProviderAvailabilityBuilder() {}

        public ProviderAvailabilityBuilder id(Long id) { this.id = id; return this; }
        public ProviderAvailabilityBuilder provider(ProviderProfile provider) { this.provider = provider; return this; }
        public ProviderAvailabilityBuilder dayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; return this; }
        public ProviderAvailabilityBuilder startTime(LocalTime startTime) { this.startTime = startTime; return this; }
        public ProviderAvailabilityBuilder endTime(LocalTime endTime) { this.endTime = endTime; return this; }
        public ProviderAvailabilityBuilder specificDate(LocalDate specificDate) { this.specificDate = specificDate; return this; }
        public ProviderAvailabilityBuilder isBooked(boolean isBooked) { this.isBooked = isBooked; return this; }
        public ProviderAvailabilityBuilder isActive(boolean isActive) { this.isActive = isActive; return this; }

        public ProviderAvailability build() {
            return new ProviderAvailability(id, provider, dayOfWeek, startTime, endTime, specificDate, isBooked, isActive);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public ProviderProfile getProvider() { return provider; }
    public void setProvider(ProviderProfile provider) { this.provider = provider; }

    public String getDayOfWeek() { return dayOfWeek; }
    public void setDayOfWeek(String dayOfWeek) { this.dayOfWeek = dayOfWeek; }

    public LocalTime getStartTime() { return startTime; }
    public void setStartTime(LocalTime startTime) { this.startTime = startTime; }

    public LocalTime getEndTime() { return endTime; }
    public void setEndTime(LocalTime endTime) { this.endTime = endTime; }

    public LocalDate getSpecificDate() { return specificDate; }
    public void setSpecificDate(LocalDate specificDate) { this.specificDate = specificDate; }

    public boolean isBooked() { return isBooked; }
    public void setBooked(boolean booked) { isBooked = booked; }

    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
}
