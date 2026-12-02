package   com.pm.billing_service;


import billing.BillingRequest;
import billing.BillingServiceGrpc;
import io.grpc.ManagedChannelBuilder;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


class BillingGrpcClientTest {
    // Implement your test cases for the gRPC client here

    @Test
    void createDummyBillingAccount() {
        // Implement your test logic here
        var channel= ManagedChannelBuilder.forAddress("localhost", 9090)
                .usePlaintext()
                .build();
        try {
            var stub= BillingServiceGrpc.newBlockingStub(channel);
            var request= BillingRequest.newBuilder()
                    .setPatientId("pe42")
                    .build();
            var response= stub.createBillingAccount(request);
            assertEquals("101", response.getAccountId());

        }finally {
            channel.shutdown();
        }
    }
}