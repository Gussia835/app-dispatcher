package ru.mealcard.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import ru.mealcard.models.AccountRefDbInfoEntity;
import ru.mealcard.utils.Constants;

import java.util.List;

import static io.quarkus.hibernate.orm.panache.PanacheEntityBase.list;

@ApplicationScoped
public class AccoutRefRepository implements PanacheRepository<AccountRefDbInfoEntity> {

    // Ищет активные счета к базам данных.
    public List<AccountRefDbInfoEntity> findActiveByAccounts(List<String> accounts) {
        return AccountRefDbInfoEntity.list(
                "account in ?1 and status = ?2",
                    Sort.by("account"),
                    accounts,
                    Constants.DB_STATUS_ACTIVE);
    }
}
