package ru.mealcard.factories.models;

import jakarta.enterprise.context.ApplicationScoped;
import ru.mealcard.models.AccountRefDbInfoEntity;

import java.time.LocalDateTime;
import java.util.UUID;

@ApplicationScoped
public class AccountRefFactory {

    public AccountRefDbInfoEntity create(String account, String jdbcUrl, String jdbcType, String status) {
        AccountRefDbInfoEntity entity = new AccountRefDbInfoEntity();
        entity.setId(UUID.randomUUID());
        entity.setAccount(account);
        entity.setJdbcUrl(jdbcUrl);
        entity.setJdbcType(jdbcType);
        entity.setStatus(status);
        entity.setInsTs(LocalDateTime.now());
        entity.setUpdTs(LocalDateTime.now());
        return entity;
    }
}