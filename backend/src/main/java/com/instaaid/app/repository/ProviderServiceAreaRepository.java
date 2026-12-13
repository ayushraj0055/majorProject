package com.instaaid.app.repository;

import com.instaaid.app.entity.ProviderProfile;
import com.instaaid.app.entity.ProviderServiceArea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProviderServiceAreaRepository extends JpaRepository<ProviderServiceArea, Long> {

    List<ProviderServiceArea> findByProvider(ProviderProfile provider);

    List<ProviderServiceArea> findByProviderId(Long providerId);

    List<ProviderServiceArea> findByCityIgnoreCase(String city);
}
