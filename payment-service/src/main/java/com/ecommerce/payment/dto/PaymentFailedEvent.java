package com.ecommerce.payment.dto;

import java.time.Instant;

/**
 * Evento publicado no tópico "pedido-pagamento-falhou".
 * 
 * Este DTO é enviado quando o pagamento de um pedido
 * é RECUSADO. O Notification Service consome este evento
 * para notificar o usuário sobre a falha.
 * 
 * Campos:
 * - orderId: identificador do pedido (correlação)
 * - status: sempre "PAYMENT_FAILED" para este evento
 * - reason: motivo da falha (ex: "Valor acima do limite")
 * - processedAt: timestamp de quando a falha ocorreu
 * 
 * Por que incluir "reason"?
 * 1. Comunicação clara — usuário sabe por que falhou
 * 2. Debugging — facilita investigar problemas
 * 3. Métricas — categorizar tipos de falha
 */
public record PaymentFailedEvent(
    String orderId,
    String status,
    String reason,
    Instant processedAt
) {}
