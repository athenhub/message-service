package com.athenhub.messageservice.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record MessageSendRequest(@NotNull UUID memberId, @NotBlank String message) {}
