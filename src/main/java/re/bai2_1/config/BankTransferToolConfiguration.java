package re.bai2_1.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;
import re.bai2_1.dto.TransferRequest;
import re.bai2_1.dto.TransferResponse;
import re.bai2_1.function.BankTransferFunction;

import java.util.function.Function;

@Configuration
public class BankTransferToolConfiguration {

    @Bean
    @Description("Thực hiện chuyển khoản giữa các tài khoản ngân hàng. " +
            "Công cụ này kiểm tra số dư tài khoản nguồn và thực hiện chuyển tiền nếu đủ số dư. " +
            "Nếu số dư không đủ, chuyển khoản sẽ bị từ chối. " +
            "Trả về trạng thái giao dịch (SUCCESS/FAILED), mã giao dịch và thông báo chi tiết.")
    public Function<TransferRequest, TransferResponse> bankTransferTool() {
        return new BankTransferFunction();
    }
}
