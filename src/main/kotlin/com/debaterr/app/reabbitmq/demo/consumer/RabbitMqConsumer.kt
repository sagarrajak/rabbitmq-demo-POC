package com.debaterr.app.reabbitmq.demo.consumer;

import com.debaterr.app.reabbitmq.demo.proto.GenericEvent
import org.slf4j.LoggerFactory
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.stereotype.Service


@Service
class RabbitMqConsumer {
    private val log = LoggerFactory.getLogger(RabbitMqConsumer::class.java)

    @RabbitListener(queues = [$$"${rabbitmq.queue.name}"])
    fun consume(message: GenericEvent) {
        if (message.hasStudent()) {
            log.info("Message student {}", message.student)
        } else {
            log.info("Message course {}", message.course)
        }
    }
}