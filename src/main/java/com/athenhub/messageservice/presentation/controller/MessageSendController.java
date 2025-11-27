package com.athenhub.messageservice.presentation.controller;

import com.athenhub.messageservice.application.MessageSendService;
import com.athenhub.messageservice.domain.dto.MessageSendRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/messages")
public class MessageSendController {

  private final MessageSendService service;

  @PostMapping
  public void send(@RequestBody MessageSendRequest request) {
    service.send(request.memberId(), request.message());
  }
}
