package Demo.service;


import Demo.dto.PaymentRequest;

public interface PaymentService {
    // 결제 데이터를 처리하는 메서드 정의
    void processPayment(PaymentRequest request);
}