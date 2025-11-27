package com.athenhub.messageservice.infrastructure.rabbitmq.subcribe.order;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(RabbitMessageProperties.class)
public class RabbitMessageConfig {

  private final RabbitMessageProperties messageProperties;

  @Bean
  public TopicExchange messageExchange() {
    return new TopicExchange(messageProperties.getExchange(), true, false);
  }

  @Bean
  public Queue messageSendQueue() {
    return QueueBuilder.durable(messageProperties.getSend().getQueue()).build();
  }

  @Bean
  public Binding messageSendQueueBinding(Queue orderCreatedQueue, TopicExchange orderExchange) {
    return BindingBuilder.bind(orderCreatedQueue)
        .to(orderExchange)
        .with(messageProperties.getSend().getRoutingKey());
  }
}
