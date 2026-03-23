package com.ecommerce.payment.producer;

import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.beans.factory.annotation.Value;

@Component
@Slf4j
@RequiredArgsConstructor
public class PaymentEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Value("${app.kafka.topic.order-paid}")
    private String orderPaidTopic;

    @Value("${app.kafka.topic.payment-failed}")
    private String paymentFailedTopic;


    /**
     * Envia um evento de pagamento realizado para o tópico Kafka correspondente.
    */

    public void sendPaid(OrderPaidEvent event) {
        log.info("[PRODUCER] Publico pedido-pago | orderId: {}", event.orderId());

        kafkaTemplate.send(orderPaidTopic, event.orderId(), event);
    }

    public void sendFailed(PaymentFailedEvent event) {
        log.info("[PRODUCER] Publico pedido-pagamento-falhou | orderId: {} | reason: {}", event.orderId(), event.reason());

        kafkaTemplate.send(paymentFailedTopic, event.orderId(), event);
    }
}
