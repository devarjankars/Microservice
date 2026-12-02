package com.pm.patientservice.Client;

import billing.BillingRequest;
import billing.BillingServiceGrpc;
import io.grpc.ManagedChannelBuilder;
import io.grpc.ManagedChannel;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.util.concurrent.TimeUnit;

@Component
public class BillingClient {

    private final ManagedChannel channel;
    private final BillingServiceGrpc.BillingServiceBlockingStub Stub;
       public BillingClient(@Value("${billing.grpc.host}") String host,
                            @Value("${billing.grpc.port}") int port) {

           this.channel=ManagedChannelBuilder.forAddress(host,port)
                   .usePlaintext()
                   .build();
           this.Stub=BillingServiceGrpc.newBlockingStub(channel);

       }
    public String createBillingAccount(String patientId){
        var billingRequest = BillingRequest.newBuilder()
                .setPatientId(patientId)
                .build();
        var response = Stub.withDeadlineAfter(5, TimeUnit.SECONDS).createBillingAccount(billingRequest);
        return response.getAccountId();
    }
    @PreDestroy
    void close(){
        channel.shutdown();
    }
}
