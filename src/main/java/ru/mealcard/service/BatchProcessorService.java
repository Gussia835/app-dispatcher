package ru.mealcard.service;

import io.micrometer.core.instrument.MeterRegistry;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.faulttolerance.Asynchronous;
import ru.mealcard.dao.DispatcherDao;
import ru.mealcard.dto.request.account.RegisterAccountRequestDto;
import ru.mealcard.dto.request.account.Target;
import ru.mealcard.factories.models.AccountRefFactory;
import ru.mealcard.models.AccountRefDbInfoEntity;
import ru.mealcard.repository.AccoutRefRepository;
import ru.mealcard.utils.Constants;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;

@ApplicationScoped
public class BatchProcessorService {

    @Inject
    private AccoutRefRepository accountRefRepository;

    @Inject
    private DispatcherDao dispatcherDao;

    @Inject
    private AccountRefFactory accountRefFactory;

    @Inject
    private MeterRegistry meterRegistry;

    @Asynchronous
    public CompletionStage<Void> processBatch(UUID batchUuid, RegisterAccountRequestDto request) {
        try {
            for (Target target : request.getTargets()) {
                for (String account : target.getAccounts()) {
                    var existing = accountRefRepository.find(
                            "account = ?1 and jdbcUrl = ?2",
                            account, target.getJdbcUrl()
                    ).firstResult();

                    if (existing == null) {
                        AccountRefDbInfoEntity ref = accountRefFactory.create(
                                account,
                                target.getJdbcUrl(),
                                target.getType(),
                                Constants.DB_STATUS_ACTIVE
                        );
                        accountRefRepository.persist(ref);
                    }
                }
            }
            dispatcherDao.finalizeBatch(batchUuid, Constants.STATUS_COMPLETED, Constants.CODE_STATUS_OK_200, null);
            meterRegistry.counter("itone_dispatcher_registrations_total", "result", "completed").increment();
            return CompletableFuture.completedFuture(null);
        } catch (Exception e) {
            dispatcherDao.finalizeBatch(batchUuid, Constants.STATUS_FAILED, Constants.CODE_STATUS_INTERNAL_500, e.getMessage());
            meterRegistry.counter("itone_dispatcher_registrations_total", "result", "failed").increment();
            return CompletableFuture.failedFuture(e);
        }
    }
}