package Demo.controller;

import Demo.dto.PaymentRequest;
import org.springframework.web.bind.annotation.*;
import Demo.service.PaymentService;


@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    private final PaymentService paymentService;

    // 생성자 주입 방식 (의존성 주입)
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/receive")
    public String receivePayment(@RequestBody PaymentRequest request) {
        // 서비스 계층으로 데이터 전달
        paymentService.processPayment(request);

        // 안드로이드 앱으로 응답 반환
        return "Server: Data received successfully!";
    }
}
