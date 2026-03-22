package com.ecommerce.payment.dto;

import java.math.BigDecimal;

/**
 * Evento recebido do tópico "pedido-criado".
 * 
 * Este DTO representa a mensagem publicada pelo Order Service
 * quando um novo pedido é criado. O Payment Service consome
 * este evento para processar o pagamento.
 * 
 * Campos:
 * - orderId: identificador único do pedido (usado para rastreabilidade)
 * - userId: identificador do usuário que fez o pedido
 * - total: valor total do pedido (usado na regra de pagamento)
 * 
 * Usamos "record" (Java 14+) porque:
 * 1. Imutável por padrão — eventos não devem ser alterados após criação
 * 2. Gera automaticamente: construtor, getters, equals, hashCode, toString
 * 3. Código mais limpo e conciso
 */
public record OrderCreatedEvent(
    String orderId,
    String userId,
    BigDecimal total
) {}
