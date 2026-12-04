package com.pm.billing_service.repository;

import com.pm.billing_service.model.BillingAccount;
import java.util.UUID;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import  org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;



@Repository
public interface BillingAccountRepository extends JpaRepository<BillingAccount, UUID> {


    Optional<BillingAccount> findByRequestId(String requestId);

    @Modifying
    @Query(value= """
             Insert into public.billings_accounts (account_id,patient_id,request_id)  
             values(:accountId,:patientId,:requestId)
             ON CONFLICT (request_id) DO NOTHING
             """, nativeQuery = true)
    int insertIfNew(@Param("accountId") UUID accountId,
                    @Param("patientId") String patientId,
                    @Param("requestId") String requestId);
}
