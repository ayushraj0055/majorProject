package com.instaaid.app.repository;

import com.instaaid.app.entity.ProviderProfile;
import com.instaaid.app.entity.ProviderSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProviderSkillRepository extends JpaRepository<ProviderSkill, Long> {

    List<ProviderSkill> findByProvider(ProviderProfile provider);

    List<ProviderSkill> findByProviderId(Long providerId);

    List<ProviderSkill> findBySkillNameIgnoreCase(String skillName);
}
