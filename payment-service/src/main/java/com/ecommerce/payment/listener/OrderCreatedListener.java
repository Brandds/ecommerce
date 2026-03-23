package com.ecommerce.payment.listener;

import org.springframework.stereotype.Component;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import com.ecommerce.payment.service.PaymentService;
import com.ecommerce.payment.producer.PaymentEventProducer;
import com.ecommerce.payment.dto.OrderCreatedEvent;

import java.time.Instant;

import org.springframework.kafka.annotation.KafkaListener;
import com.ecommerce.payment.dto.OrderPaidEvent;

@Component
@Slf4j
@RequiredArgsConstructor
public class OrderCreatedListener {
    
    private final PaymentService paymentService;
    private final PaymentEventProducer paymentEventProducer; 


    @KafkaListener(
        topics = "${app.kafka.topic.order-created}",
        groupId = "$payment-service"
    )
    public void consume(OrderCreatedEvent event) {
        log.info(">>> [LISTENER] Recebido pedido-criado | orderId: {}", event.orderId);
        
        try {
            boolean aprroved = paymentService.processPayment(event);

            if(aprroved) {
                paymentEventProducer.sendPaid(new OrderPaidEvent(
                    event.orderId(),
                    "PAID",
                    Instant.now()
                ));
            }else{
                paymentEventProducer.sendFailed(new PaymentFailedEvent(
                    event.orderId(),
                    "PAYMENT_FAILED",
                    "Valor acima do limite",
                    Instant.now()
                ));
            }

            log.info(">>> [LISTENER] Finalizado pedido {} | resultado: {}",
                event.orderId(),
                aprroved ? "APROVADO" : "RECUSADO"
            );
        } catch (Exception e) {
            log.error(">>> [LISTENER] Erro ao processar pedido {} | error: {}",
                event.orderId(),
                e.getMessage()
            );
            throw e;
        }
      
    }
}
