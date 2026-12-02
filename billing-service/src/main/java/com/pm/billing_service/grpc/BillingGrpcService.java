package com.pm.billing_service.grpc;


import net.devh.boot.grpc.server.service.GrpcService;
import billing.BillingRequest;
import billing.BillingResponse;
import billing.BillingServiceGrpc;
import io.grpc.stub.StreamObserver;

import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import org.springframework.http.HttpStatus;

@GrpcService 

public class BillingGrpcService extends BillingServiceGrpc.BillingServiceImplBase {
    // Implement your gRPC service methods here

    @Override
    public void createBillingAccount( BillingRequest  request, StreamObserver<BillingResponse> responseObserver){

        if(request.getPatientId().isBlank()){
            responseObserver.onError(Status.INVALID_ARGUMENT
                    .withDescription("Patient ID cannot be blank")
                    .asRuntimeException());
            return;
        }

        BillingResponse response =  BillingResponse.newBuilder()
        .setAccountId("101")
        .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}