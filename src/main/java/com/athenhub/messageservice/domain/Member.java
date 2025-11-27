package com.athenhub.messageservice.domain;

import jakarta.persistence.Embeddable;
import java.util.Objects;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member {
  private UUID memberId;
  private String slackId;

  private Member(UUID memberId, String slackId) {
    this.memberId = Objects.requireNonNull(memberId);
    this.slackId = Objects.requireNonNull(slackId);
  }

  public static Member of(UUID memberId, String slackId) {
    return new Member(memberId, slackId);
  }
}
