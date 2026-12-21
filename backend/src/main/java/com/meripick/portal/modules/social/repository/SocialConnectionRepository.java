package com.meripick.portal.modules.social.repository;

import com.meripick.portal.modules.social.entity.SocialConnectionEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class SocialConnectionRepository implements PanacheRepository<SocialConnectionEntity> {
    public Optional<SocialConnectionEntity> findActive() {
        return find("active = true").firstResultOptional();
    }
}
