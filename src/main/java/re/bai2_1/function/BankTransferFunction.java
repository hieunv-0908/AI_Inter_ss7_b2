package re.bai2_1.function;

import org.springframework.stereotype.Component;
import re.bai2_1.dto.TransferRequest;
import re.bai2_1.dto.TransferResponse;

import java.util.UUID;
import java.util.function.Function;

@Component
public class BankTransferFunction implements Function<TransferRequest, TransferResponse> {

    private static final double DEFAULT_BALANCE = 10000000.0; // 10 million VND default balance

    @Override
    public TransferResponse apply(TransferRequest request) {
        // Simulate Core Banking transfer process
        if (request.getAmount() <= 0) {
            return new TransferResponse("FAILED", null, "Transfer amount must be greater than 0");
        }

        if (request.getAmount() > DEFAULT_BALANCE) {
            return new TransferResponse("FAILED", null, 
                String.format("Insufficient balance. Available: %.2f, Requested: %.2f", 
                    DEFAULT_BALANCE, request.getAmount()));
        }

        // Simulate successful transfer
        String transactionId = UUID.randomUUID().toString();
        return new TransferResponse("SUCCESS", transactionId, 
            String.format("Transfer of %.2f from %s to %s completed successfully", 
                request.getAmount(), request.getSourceAccount(), request.getDestinationAccount()));
    }
}
