package com.growmighty.lectures.firstday.payment.infrastructure;

import com.growmighty.lectures.firstday.payment.application.PaymentGateway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class FakePaymentGateway implements PaymentGateway {
    private final AtomicLong sequence = new AtomicLong(1);

    // 실습용 "PG사 점검 중" 스위치 — application.yml 의 값을 읽고, 바꾼 값은 재시작해야 반영된다.
    // 0 이면 평소처럼 즉시 승인, 30000 이면 승인 한 건에 30초가 걸리는 '느려진 PG'가 된다.
    @Value("${payment.demo.delay-ms:0}")
    private long delayMs;

    @Override
    public PgApproval approve(BigDecimal amount) {
        simulateSlowPg();
        String transactionId = "PG-" + sequence.getAndIncrement();
        return new PgApproval(transactionId);
    }

    @Override
    public void cancel(String pgTransactionId) {
        simulateSlowPg();
    }

    private void simulateSlowPg() {
        if (delayMs <= 0) return;
        try {
            Thread.sleep(delayMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
