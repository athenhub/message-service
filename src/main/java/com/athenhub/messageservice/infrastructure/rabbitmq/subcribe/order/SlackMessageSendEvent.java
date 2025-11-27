package com.athenhub.messageservice.infrastructure.rabbitmq.subcribe.order;

import java.util.UUID;

public record SlackMessageSendEvent(UUID memberId, String message) {}
