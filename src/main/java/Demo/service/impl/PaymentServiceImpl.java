package Demo.service.impl;

import Demo.dto.PaymentRequest;
import Demo.service.PaymentService;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Override
    public void processPayment(PaymentRequest request) {
        // 1. 단순 로그 출력 (테스트용)
        System.out.println("----- 서비스 계층 데이터 수신 -----");
        System.out.println("발신처: " + request.getSender());
        System.out.println("내용: " + request.getContent());
        System.out.println("금액: " + request.getAmount());

        // 2. 추가 로직 (예: 특정 단어 포함 시 별도 처리)
        if (request.getContent().contains("취소")) {
            System.out.println("결제 취소 건입니다.");
        }

        // TODO: 나중에 이 부분에 Repository를 주입받아 DB 저장 코드를 작성합니다.
    }
}
