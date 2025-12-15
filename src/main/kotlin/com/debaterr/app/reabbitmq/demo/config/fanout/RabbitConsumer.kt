package com.debaterr.app.reabbitmq.demo.config.fanout

import com.debaterr.app.reabbitmq.demo.proto.GenericEvent
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.amqp.rabbit.listener.ConsumeOkEvent
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.stereotype.Component
import org.springframework.stereotype.Service

//@ConditionalOnProperty(
//    prefix = "rabbitmq",
//    name = ["mode"],
//    havingValue = "pubsub",
//    matchIfMissing = false
//)
@Component
class RabbitConsumer {

    @RabbitListener(queues = [$$"${rabbitmq.fanoutexchange.queue1}"])
    fun firstQueueConsumer(event: GenericEvent) {
        println(" [1] Frist queue Received log: $event");
    }

    @RabbitListener(queues = [$$"${rabbitmq.fanoutexchange.queue2}"])
    fun secondQueueConsumer(event: GenericEvent) {
        println(" [2] second queue Received log: $event");
    }
}