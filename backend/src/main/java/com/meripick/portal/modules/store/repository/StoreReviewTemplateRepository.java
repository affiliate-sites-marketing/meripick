package com.meripick.portal.modules.store.repository;

import com.meripick.portal.modules.store.entity.StoreReviewTemplateEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class StoreReviewTemplateRepository implements PanacheRepository<StoreReviewTemplateEntity> {
}
