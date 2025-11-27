package net.javaguide.springboot_rabbitmq_tutorial.config;

import com.rabbitmq.client.AMQP;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    @Value("${rabbitmq.queue.name}")
    private String queue;

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;
    // Spring Bean para Queue RabbitMQ

    @Bean
    public Queue queue (){
        return new Queue(queue);
    }
    // Spring Bean for RabbitMQ Exchange
    @Bean
    public TopicExchange topicExchange(){
        return new TopicExchange(exchange);
    }

    // binding between queue and exchange using a routing key
    @Bean
    public Binding binding(){
        return BindingBuilder.bind(queue())
                .to(topicExchange())
                .with(routingKey);
    }
    // ConnectionFactory
    // RabbitTemplate
    // RabbitAdmin

    // NÃO PRECISAM SER CONFIGURADOS POIS SPRING CONFIGURA AUTOMATICAMENTE
}
