package com.meripick.portal.modules.ai.repository;

import com.meripick.portal.modules.ai.entity.AiProviderConfigEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class AiProviderConfigRepository implements PanacheRepository<AiProviderConfigEntity> {
}
