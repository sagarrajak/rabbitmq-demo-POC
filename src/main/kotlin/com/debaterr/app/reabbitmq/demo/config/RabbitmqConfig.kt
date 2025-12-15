package com.debaterr.app.reabbitmq.demo.config;



import org.springframework.amqp.core.*
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory
import org.springframework.amqp.rabbit.core.RabbitMessagingTemplate
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.amqp.rabbit.connection.ConnectionFactory;


@Configuration
class RabbitmqConfig {
     @Value($$"${rabbitmq.queue.name}")
     lateinit var queueName: String;

    @Value($$"${rabbitmq.exchange.name}")
    lateinit var exchangeName: String;

    @Value($$"${rabbitmq.routingkey.name}")
    lateinit var routingKey: String;


    @Bean fun getQueue(): Queue = Queue(queueName);

    @Bean
    fun getTopicExchange() = TopicExchange(exchangeName)

    //binding between queue and exchange
    @Bean
    fun getBinding(): Binding {
        return BindingBuilder
                .bind(getQueue())
                .to(getTopicExchange())
                .with(routingKey);
    }

    @Bean
    fun rabbitMessagingTemplate(rabbitTemplate: RabbitTemplate): RabbitMessagingTemplate {
        rabbitTemplate.messageConverter = ProtobufMessageConverter()
        val rabbitMessagingTemplate = RabbitMessagingTemplate()
        rabbitMessagingTemplate.rabbitTemplate = rabbitTemplate
        return rabbitMessagingTemplate
    }

    @Bean
    fun rabbitListenerContainerFactory(connectionFactory: ConnectionFactory): SimpleRabbitListenerContainerFactory {
        val factory = SimpleRabbitListenerContainerFactory()
        factory.setConnectionFactory(connectionFactory)
        factory.setMessageConverter(ProtobufMessageConverter())
        factory.setAcknowledgeMode(AcknowledgeMode.AUTO)
        return factory
    }

    //ConnectionFactory
    //RabbitTemplate
    //RabbitAdmin
}