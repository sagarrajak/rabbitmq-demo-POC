package com.debaterr.app.reabbitmq.demo.config.directexchange

import com.debaterr.app.reabbitmq.demo.proto.GenericEvent
import org.springframework.amqp.core.DirectExchange
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.stereotype.Component

@Component
class DirectExchangeProducer(
    private val rabbitTemplate: RabbitTemplate,
    private val directExchange: DirectExchange
) {
    fun convertAndSend(event: GenericEvent, severity: String) {
        rabbitTemplate.convertAndSend(directExchange.name, severity, event)
    }
}