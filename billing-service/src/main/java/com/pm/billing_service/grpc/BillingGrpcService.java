
package com.pm.billing_service.grpc;



import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;
import com.pm.billing_service.services.BillingAccountService;
import io.grpc.Status;
import  billing.BillingServiceGrpc;
import billing.BillingRequest;
import billing.BillingResponse;


@GrpcService
public class BillingGrpcService extends BillingServiceGrpc.BillingServiceImplBase {


    private final BillingAccountService accountService;

    public BillingGrpcService(BillingAccountService accountService) {
        this.accountService = accountService;
    }


    @Override
    public void createBillingAccount(BillingRequest request, StreamObserver<BillingResponse> responseObserver) {
        String patintId = request.getPatientId();
        String requestId = request.getRequestId();

        if(patintId.isBlank() || requestId.isBlank()){
            responseObserver.onError(Status.INVALID_ARGUMENT
                    .withDescription("PatientId || RequestId must be provided.")
                    .asRuntimeException());
            return;
        }
        String accountId;
        try {
            accountId = accountService.openAccount(patintId, requestId);
        } catch (IllegalArgumentException e) {
            responseObserver.onError(Status.ALREADY_EXISTS
                    .withDescription(e.getMessage())
                    .asRuntimeException());
            return;
        } catch (Exception e) {
            responseObserver.onError(Status.INTERNAL
                    .withDescription("Internal server error: " + e.getMessage())
                    .asRuntimeException());
            return;
        }
        BillingResponse response = BillingResponse.newBuilder()
                .setAccountId(accountId)
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();


    }








}