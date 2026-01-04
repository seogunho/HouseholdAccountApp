package Demo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequest {
    private String sender;
    private String content;
    private String amount;
}