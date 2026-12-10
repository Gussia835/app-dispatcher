package ru.mealcard.factories.models;

import jakarta.enterprise.context.ApplicationScoped;
import ru.mealcard.models.DispatcherTransEntity;
import ru.mealcard.utils.Constants;

import java.time.LocalDateTime;
import java.util.UUID;

@ApplicationScoped
public class TransFactory {

    public DispatcherTransEntity create(String requestId, String systemId, String reqData) {
        DispatcherTransEntity trans = new DispatcherTransEntity();
        trans.setId(UUID.fromString(requestId));
        trans.setProtocolType(Constants.PROTOCOL_REST);
        trans.setSystemId(systemId);
        trans.setReqData(reqData);
        trans.setStatus(Constants.STATUS_PROGRESS);
        trans.setInsTs(LocalDateTime.now());
        trans.setUpdTs(LocalDateTime.now());
        return trans;
    }

    public DispatcherTransEntity createBatchRecord(UUID batchUuid, String systemId, String reqData) {
        DispatcherTransEntity trans = new DispatcherTransEntity();
        trans.setId(batchUuid);
        trans.setProtocolType(Constants.PROTOCOL_REST);
        trans.setSystemId(systemId);
        trans.setReqData(reqData);
        trans.setStatus(Constants.STATUS_PROGRESS);
        trans.setInsTs(LocalDateTime.now());
        trans.setUpdTs(LocalDateTime.now());
        return trans;
    }
}