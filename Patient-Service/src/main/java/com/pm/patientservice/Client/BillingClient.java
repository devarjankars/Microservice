package com.pm.patientservice.Client;

import billing.BillingRequest;
import billing.BillingResponse;
import io.grpc.ManagedChannelBuilder;
import io.grpc.ManagedChannel;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import java.util.concurrent.TimeUnit;

@Component
public class BillingClient {

    private final ManagedChannel  channel =ManagedChannelBuilder
            .forAddress("127.0.0.1", 9090)
            .usePlaintext()
            .build();

    private final BillingServiceGrpc.BillingServiceBlockingStub billingServiceBlockingStub
            = BillingServiceGrpc.newBlockingStub(channel);

    public String createBillingAccount(String patientId){
        var billingRequest = BillingRequest.newBuilder()
                .setPatientId(patientId)
                .build();
        var response = billingServiceBlockingStub.withDeadlineAfter(5, TimeUnit.SECONDS).createBillingAccount(billingRequest);
        return response.getBillingId();
    }
    @PreDestroy
    void close(){
        channel.shutdown();
    }
}
