package com.debaterr.app.reabbitmq.demo.config.directexchange

import org.springframework.amqp.core.Binding
import org.springframework.amqp.core.BindingBuilder
import org.springframework.amqp.core.DirectExchange
import org.springframework.amqp.core.Queue
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration


@Configuration
class RabbitConfigRoutingConfig {
    companion object {
        const val DIRECT_EXCHANGE = "direct.logs"
        val ROUTING_KEYS = arrayOf("info", "warning", "error")
    }

    @Bean
    fun directExchange(): DirectExchange =
        DirectExchange(DIRECT_EXCHANGE)

    @Bean
    fun errorQueue(): Queue =
        Queue("error.queue")

    @Bean
    fun errorBinding(exchange: DirectExchange): Binding =
        BindingBuilder
            .bind(errorQueue())
            .to(exchange)
            .with("error")

    // Optional: info queue + binding
    @Bean
    fun infoQueue(): Queue =
        Queue("info.queue")

    @Bean
    fun infoBinding(exchange: DirectExchange): Binding =
        BindingBuilder
            .bind(infoQueue())
            .to(exchange)
            .with("info")

    // Optional: warning queue + binding
    @Bean
    fun warningQueue(): Queue =
        Queue("warning.queue")

    @Bean
    fun warningBinding(exchange: DirectExchange): Binding =
        BindingBuilder
            .bind(warningQueue())
            .to(exchange)
            .with("warning")
}