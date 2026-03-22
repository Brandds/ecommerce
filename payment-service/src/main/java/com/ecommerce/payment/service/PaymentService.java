package com.ecommerce.payment.service;


import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PaymentService {
    
    private static final BigDecimal PAYMENT_LIMIT = new BigDecimal("1000.00");


    public boolean processPayment(OrderCreatedEvent event){
        log.info("Processando pagamento para pedido: {}", event.orderId());

        var approved = event.total().compareTo(PAYMENT_LIMIT) <= 0;
        if(approved){
            log.info("Pagamento aprovado para pedido: {}", event.orderId());
        } else {
            log.warn("Pagamento recusado para pedido: {}. Valor: {}", event.orderId(), event.total());
        }

        return approved;
    }
    
}
