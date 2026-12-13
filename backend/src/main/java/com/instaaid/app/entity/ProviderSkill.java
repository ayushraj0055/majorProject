package com.instaaid.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "provider_skills")
public class ProviderSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "provider_id", nullable = false)
    @JsonIgnore
    private ProviderProfile provider;

    @Column(nullable = false, length = 100)
    private String skillName;

    @Column(length = 50)
    private String proficiencyLevel = "ADVANCED";

    private boolean certified = true;

    public ProviderSkill() {}

    public ProviderSkill(Long id, ProviderProfile provider, String skillName, String proficiencyLevel, boolean certified) {
        this.id = id;
        this.provider = provider;
        this.skillName = skillName;
        this.proficiencyLevel = proficiencyLevel;
        this.certified = certified;
    }

    public static ProviderSkillBuilder builder() {
        return new ProviderSkillBuilder();
    }

    public static class ProviderSkillBuilder {
        private Long id;
        private ProviderProfile provider;
        private String skillName;
        private String proficiencyLevel = "ADVANCED";
        private boolean certified = true;

        public ProviderSkillBuilder id(Long id) { this.id = id; return this; }
        public ProviderSkillBuilder provider(ProviderProfile provider) { this.provider = provider; return this; }
        public ProviderSkillBuilder skillName(String skillName) { this.skillName = skillName; return this; }
        public ProviderSkillBuilder proficiencyLevel(String proficiencyLevel) { this.proficiencyLevel = proficiencyLevel; return this; }
        public ProviderSkillBuilder certified(boolean certified) { this.certified = certified; return this; }

        public ProviderSkill build() {
            return new ProviderSkill(id, provider, skillName, proficiencyLevel, certified);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public ProviderProfile getProvider() { return provider; }
    public void setProvider(ProviderProfile provider) { this.provider = provider; }

    public String getSkillName() { return skillName; }
    public void setSkillName(String skillName) { this.skillName = skillName; }

    public String getProficiencyLevel() { return proficiencyLevel; }
    public void setProficiencyLevel(String proficiencyLevel) { this.proficiencyLevel = proficiencyLevel; }

    public boolean isCertified() { return certified; }
    public void setCertified(boolean certified) { this.certified = certified; }
}
