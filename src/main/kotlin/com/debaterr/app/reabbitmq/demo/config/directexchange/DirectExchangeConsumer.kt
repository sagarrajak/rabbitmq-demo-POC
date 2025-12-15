package com.debaterr.app.reabbitmq.demo.config.directexchange

import com.debaterr.app.reabbitmq.demo.proto.GenericEvent
import org.slf4j.LoggerFactory
import org.springframework.amqp.core.DirectExchange
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.stereotype.Component

@Component
class DirectExchangeConsumer(
    private val rabbitTemplate: RabbitTemplate,
    private val directExchange: DirectExchange
) {
    private val log = LoggerFactory.getLogger(DirectExchangeConsumer::class.java);
    @RabbitListener(queues = ["error.queue"])
    fun messageListenerError(event: GenericEvent) {
        log.info("event received for error $event")
    }

    @RabbitListener(queues = ["warning.queue"])
    fun messageListenerWarning(event: GenericEvent) {
        log.info("message received for warning $event")
    }

    @RabbitListener(queues = ["info.queue"])
    fun messageListenerInfo(event: GenericEvent) {
        log.info("message received for info $event")
    }
}