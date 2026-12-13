package com.instaaid.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "provider_service_areas")
public class ProviderServiceArea {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id", nullable = false)
    @JsonIgnore
    private ProviderProfile provider;

    @Column(nullable = false, length = 100)
    private String areaName;

    @Column(length = 20)
    private String postalCode;

    @Column(length = 100)
    private String city;

    private Double latitude;

    private Double longitude;

    private Double maxRadiusKm = 20.0;

    public ProviderServiceArea() {}

    public ProviderServiceArea(Long id, ProviderProfile provider, String areaName, String postalCode,
                               String city, Double latitude, Double longitude, Double maxRadiusKm) {
        this.id = id;
        this.provider = provider;
        this.areaName = areaName;
        this.postalCode = postalCode;
        this.city = city;
        this.latitude = latitude;
        this.longitude = longitude;
        this.maxRadiusKm = maxRadiusKm;
    }

    public static ProviderServiceAreaBuilder builder() {
        return new ProviderServiceAreaBuilder();
    }

    public static class ProviderServiceAreaBuilder {
        private Long id;
        private ProviderProfile provider;
        private String areaName;
        private String postalCode;
        private String city;
        private Double latitude;
        private Double longitude;
        private Double maxRadiusKm = 20.0;

        ProviderServiceAreaBuilder() {}

        public ProviderServiceAreaBuilder id(Long id) { this.id = id; return this; }
        public ProviderServiceAreaBuilder provider(ProviderProfile provider) { this.provider = provider; return this; }
        public ProviderServiceAreaBuilder areaName(String areaName) { this.areaName = areaName; return this; }
        public ProviderServiceAreaBuilder postalCode(String postalCode) { this.postalCode = postalCode; return this; }
        public ProviderServiceAreaBuilder city(String city) { this.city = city; return this; }
        public ProviderServiceAreaBuilder latitude(Double latitude) { this.latitude = latitude; return this; }
        public ProviderServiceAreaBuilder longitude(Double longitude) { this.longitude = longitude; return this; }
        public ProviderServiceAreaBuilder maxRadiusKm(Double maxRadiusKm) { this.maxRadiusKm = maxRadiusKm; return this; }

        public ProviderServiceArea build() {
            return new ProviderServiceArea(id, provider, areaName, postalCode, city, latitude, longitude, maxRadiusKm);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public ProviderProfile getProvider() { return provider; }
    public void setProvider(ProviderProfile provider) { this.provider = provider; }

    public String getAreaName() { return areaName; }
    public void setAreaName(String areaName) { this.areaName = areaName; }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }

    public Double getMaxRadiusKm() { return maxRadiusKm; }
    public void setMaxRadiusKm(Double maxRadiusKm) { this.maxRadiusKm = maxRadiusKm; }
}
