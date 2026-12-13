package com.instaaid.app.dto;

public class AuthResponse {

    private String tokenType = "Bearer";
    private String token;
    private Long id;
    private String email;
    private String fullName;
    private String role;
    private String phone;
    private String address;
    private String city;
    private Double latitude;
    private Double longitude;

    public AuthResponse() {}

    public AuthResponse(String tokenType, String token, Long id, String email, String fullName,
                        String role, String phone, String address, String city,
                        Double latitude, Double longitude) {
        this.tokenType = tokenType != null ? tokenType : "Bearer";
        this.token = token;
        this.id = id;
        this.email = email;
        this.fullName = fullName;
        this.role = role;
        this.phone = phone;
        this.address = address;
        this.city = city;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public static AuthResponseBuilder builder() {
        return new AuthResponseBuilder();
    }

    public static class AuthResponseBuilder {
        private String tokenType = "Bearer";
        private String token;
        private Long id;
        private String email;
        private String fullName;
        private String role;
        private String phone;
        private String address;
        private String city;
        private Double latitude;
        private Double longitude;

        AuthResponseBuilder() {}

        public AuthResponseBuilder tokenType(String tokenType) { this.tokenType = tokenType; return this; }
        public AuthResponseBuilder token(String token) { this.token = token; return this; }
        public AuthResponseBuilder id(Long id) { this.id = id; return this; }
        public AuthResponseBuilder email(String email) { this.email = email; return this; }
        public AuthResponseBuilder fullName(String fullName) { this.fullName = fullName; return this; }
        public AuthResponseBuilder role(String role) { this.role = role; return this; }
        public AuthResponseBuilder phone(String phone) { this.phone = phone; return this; }
        public AuthResponseBuilder address(String address) { this.address = address; return this; }
        public AuthResponseBuilder city(String city) { this.city = city; return this; }
        public AuthResponseBuilder latitude(Double latitude) { this.latitude = latitude; return this; }
        public AuthResponseBuilder longitude(Double longitude) { this.longitude = longitude; return this; }

        public AuthResponse build() {
            return new AuthResponse(tokenType, token, id, email, fullName, role, phone, address, city, latitude, longitude);
        }
    }

    public String getTokenType() { return tokenType; }
    public void setTokenType(String tokenType) { this.tokenType = tokenType; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
}
