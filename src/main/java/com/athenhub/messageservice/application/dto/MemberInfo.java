package com.athenhub.messageservice.application.dto;

import java.util.UUID;

public record MemberInfo(UUID memberId, String slackId) {}
