package com.pm.billing_service.repository;

import com.pm.billing_service.model.BillingAccount;
import java.util.UUID;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface BillingaccountRepository extends JpaRepository<BillingAccount, UUID> {


    Optional<BillingAccount> findByRequestId(UUID id);

    @Modifying
    @Query(value= """
             Insert into public.billings_accounts (account_id,patient_id,request_id)  
             values(:accountId,:patientId,:requestId)
             ON CONFLICT (request_id) DO NOTHING
             """, nativeQuery = true)
    int insertIfnew(@Param("accountId") UUID accountId,
                    @Param("patientId") UUID patientId,
                    @Param("requestId") UUID requestId);
}
