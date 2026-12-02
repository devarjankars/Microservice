import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService 

public class BillingGrpcService extends BillingServiceGrpc.BillingServiceImplBase {
    // Implement your gRPC service methods here

    @Override
    public void createBilling( BillingRequest  request, StreamObserver<BillingResponse> responseObserver){


        BillingResponse response =  BillingResponse.newBuilder()
        .setAccountId("101")
        .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}