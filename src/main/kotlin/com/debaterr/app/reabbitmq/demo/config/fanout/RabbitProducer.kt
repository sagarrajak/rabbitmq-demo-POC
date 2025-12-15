package com.debaterr.app.reabbitmq.demo.config.fanout

import com.debaterr.app.reabbitmq.demo.proto.GenericEvent
import org.springframework.amqp.core.FanoutExchange
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.stereotype.Component

//@ConditionalOnProperty(
//    prefix = "rabbitmq",
//    name = ["mode"],
//    havingValue = "pubsub",
//    matchIfMissing = false
//)
@Component
class RabbitProducer(
    private val  rabbitTemplate: RabbitTemplate,
    private val fanoutExchange: FanoutExchange
) {
    public fun sendMessage(event: GenericEvent) {
        rabbitTemplate.convertAndSend( fanoutExchange.name, "", event);
    }
}