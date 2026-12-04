package com.pm.billing_service.services;

import com.pm.billing_service.repository.BillingAccountRepository
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.sterotype.Service;
import com.pm.billing_service.model.BillingAccount;



@Service
public class BillingAccountService {

    private final BillingAccountRepository billingAccountRepository;

    public  BillingAccountService(BillingAccountRepository billingAccountRepository) {
        this.billingAccountRepository = billingAccountRepository;
    }

    @Transactional
    public String openAccount(String patientId, String requestId) {
        UUID accountId = UUID.randomUUID();

        int insertedRows = billingAccountRepository.insertIfNew(accountId, patientId, requestId);
        if(insertedRows==1){
            return accountId.toString();
        }

        var existingAccount = billingAccountRepository.findByRequestId(requestId)
                .orElseThrow(() -> new IllegalArgumentException("Account with requestId missing after conflict " + requestId));


        if(!existingAccount.getPatientId().equals(patientId)){
            throw new IllegalArgumentException("Account with requestId " + requestId + " exists for a different patient.");
        }

        return existingAccount.getId().toString();
    }






}
