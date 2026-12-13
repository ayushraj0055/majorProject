package com.instaaid.app.repository;

import com.instaaid.app.entity.ProviderProfile;
import com.instaaid.app.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProviderProfileRepository extends JpaRepository<ProviderProfile, Long> {

    Optional<ProviderProfile> findByUser(User user);

    Optional<ProviderProfile> findByUserId(Long userId);

    List<ProviderProfile> findByServiceType(String serviceType);

    List<ProviderProfile> findByServiceTypeAndIsAvailableTrue(String serviceType);
}
