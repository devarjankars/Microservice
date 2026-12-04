package com.pm.billing_service.model;
import java.util.UUID;
import  jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "billing_accounts", schema = "public")
public class BillingAccount {

    @Id
    @Column(name = "account_id", nullable = false)
    private UUID accountId;

    @Column(name = "patient_id", nullable = false)
    private String patientId;

    @Column(name = "request_id", nullable = false, unique = true)
    private String requestId;

    protected BillingAccount() {
        // Default constructor for JPA
    }


    public UUID getAccountId() {
        return accountId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getRequestId() {
        return requestId;
    }
}
