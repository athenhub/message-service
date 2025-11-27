package com.athenhub.messageservice.domain;

import com.athenhub.messageservice.global.domain.AbstractTimeEntity;
import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.util.Objects;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "p_message_history")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MessageHistory extends AbstractTimeEntity {

  @EmbeddedId private MessageHistoryId id;

  @Embedded
  @AttributeOverrides({
    @AttributeOverride(name = "memberId", column = @Column(name = "receiver_member_id")),
    @AttributeOverride(name = "slackId", column = @Column(name = "receiver_slack_id")),
  })
  private Member receiver;

  private String message;

  private MessageHistory(MessageHistoryId id, Member receiver, String message) {
    this.id = Objects.requireNonNull(id);
    this.receiver = Objects.requireNonNull(receiver);
    this.message = Objects.requireNonNull(message);
  }

  public static MessageHistory create(UUID memberId, String slackId, String message) {
    return new MessageHistory(MessageHistoryId.create(), Member.of(memberId, slackId), message);
  }
}
