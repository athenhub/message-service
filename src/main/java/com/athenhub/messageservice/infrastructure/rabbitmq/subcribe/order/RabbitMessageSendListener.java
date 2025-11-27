package com.athenhub.messageservice.infrastructure.rabbitmq.subcribe.order;

import com.athenhub.messageservice.application.MessageSendService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RabbitMessageSendListener {

  private final MessageSendService messageSendService;

  @RabbitListener(queues = "${rabbit.message.send.queue}")
  public void listen(SlackMessageSendEvent event) {
    messageSendService.send(event.memberId(), event.message());
  }
}
