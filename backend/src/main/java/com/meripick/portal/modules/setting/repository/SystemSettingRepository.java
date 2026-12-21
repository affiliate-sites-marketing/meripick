package com.meripick.portal.modules.setting.repository;

import com.meripick.portal.modules.setting.entity.SystemSettingEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class SystemSettingRepository implements PanacheRepository<SystemSettingEntity> {

    public Optional<SystemSettingEntity> findByKey(String key) {
        return find("settingKey = ?1", key).firstResultOptional();
    }
}
