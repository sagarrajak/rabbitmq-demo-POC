package com.debaterr.app.reabbitmq.demo.config.fanout

import org.springframework.amqp.core.Binding
import org.springframework.amqp.core.BindingBuilder
import org.springframework.amqp.core.FanoutExchange
import org.springframework.amqp.core.Queue
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

//Only when pub/sub is enabled
//             +----------+
//               | Producer |
//               +-----+----+
//                     |
//                     v
//               +-----+-----+
//               | Fanout    |
//               | Exchange  |
//               +-----+-----+
//                     |
//         +-----------+-----------+
//         |           |           |
//         v           v           v
//+--------+----+ +----+------+ +---+-------+
//| Queue1     | | Queue2    | | Queue3    |
//+------------+ +-----------+ +-----------+
//      |             |             |
//      v             v             v
//+-----+-----+ +-----+-----+ +-----+-----+
//| Consumer1 | | Consumer2 | | Consumer3 |
//+-----------+ +-----------+ +-----------+
//@ConditionalOnProperty(
//    prefix = "rabbitmq",
//    name = ["mode"],
//    havingValue = "pubsub",
//    matchIfMissing = false
//)
@Configuration
class RabitMqConfigPubSubConfig {
    @Value( $$"${rabbitmq.fanoutexchange.name}")
    lateinit var name: String;

    @Value( $$"${rabbitmq.fanoutexchange.queue1}")
    lateinit var queue1: String;

    @Value( $$"${rabbitmq.fanoutexchange.queue2}")
    lateinit var queue2: String;

    @Bean()
    fun fanoutExchange(): FanoutExchange {
        return FanoutExchange(name)
     }

    @Bean()
    fun queue1(): Queue {
        return Queue(queue1)
    }

    @Bean()
    fun queue2(): Queue {
        return Queue(queue2)
    }

    @Bean
    fun binding(): Binding {
        return BindingBuilder.bind(queue1()).to(fanoutExchange());
    }

    @Bean
    fun binding2(): Binding {
        return BindingBuilder.bind(queue2()).to(fanoutExchange());
    }
}