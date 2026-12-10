package ru.mealcard.dao;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import ru.mealcard.factories.models.TransFactory;
import ru.mealcard.models.AccountRefDbInfoEntity;
import ru.mealcard.models.DispatcherTransEntity;
import ru.mealcard.repository.AccoutRefRepository;
import ru.mealcard.repository.TransRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@ApplicationScoped
public class DispatcherDao {

    @Inject
    TransFactory transFactory;

    @Inject
    TransRepository transRepository;

    @Inject
    AccoutRefRepository accoutRefRepository;

    // сохраняем в trans
    public DispatcherTransEntity saveTrans(String requestId, String systemId, String reqData) {
        DispatcherTransEntity trans = transFactory.create(requestId, systemId, reqData);
        transRepository.save(trans);
        return trans;
    }

    public DispatcherTransEntity saveBatchTrans(UUID batchUuid, String systemId, String reqData) {
        DispatcherTransEntity trans = transFactory.createBatchRecord(batchUuid, systemId, reqData);
        transRepository.save(trans);
        return trans;
    }

    //Обновляем значение в trans
    public void updateTrans(DispatcherTransEntity trans, String status, String code, String desc, String respData) {
        transRepository.updateResult(trans, status, code, desc, respData);
    }

    // находим по счетам
    public List<AccountRefDbInfoEntity> findByAccounts(List<String> accounts) {
        return accoutRefRepository.findActiveByAccounts(accounts);
    }

    public boolean existsByBatchUuid(UUID batchUuid) {
        return transRepository.existsById(batchUuid);
    }

    public Optional<DispatcherTransEntity> findByBatchUuid(UUID batchUuid) {
        return transRepository.findById(batchUuid);
    }

    @Transactional
    public void finalizeBatch(UUID batchUuid, String status, String code, String desc) {
        transRepository.findById(batchUuid).ifPresent(t -> {
            transRepository.updateStatus(t, status, code, desc);
        });
    }
}
