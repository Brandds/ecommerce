package com.ecommerce.payment.dto;

import java.time.Instant;

/**
 * Evento publicado no tópico "pedido-pago".
 * 
 * Este DTO é enviado quando o pagamento de um pedido
 * é processado com SUCESSO. O Inventory Service e o
 * Notification Service consomem este evento.
 * 
 * Campos:
 * - orderId: identificador do pedido (correlação com evento original)
 * - status: sempre "PAID" para este evento
 * - processedAt: timestamp de quando o pagamento foi processado
 * 
 * Por que incluir "processedAt"?
 * 1. Auditoria — saber exatamente quando o pagamento aconteceu
 * 2. Métricas — calcular tempo entre criação e pagamento
 * 3. Ordenação — em caso de eventos fora de ordem
 */
public record OrderPaidEvent(
    String orderId,
    String status,
    Instant processedAt
) {}
