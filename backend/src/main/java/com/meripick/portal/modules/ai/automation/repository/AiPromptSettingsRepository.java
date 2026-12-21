package com.meripick.portal.modules.ai.automation.repository;

import com.meripick.portal.modules.ai.automation.entity.AiPromptSettingsEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class AiPromptSettingsRepository implements PanacheRepository<AiPromptSettingsEntity> {
    public Optional<AiPromptSettingsEntity> findFirst() {
        return findAll().firstResultOptional();
    }
}
