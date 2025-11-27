package com.athenhub.messageservice.application;

import com.athenhub.messageservice.application.dto.MemberInfo;
import com.athenhub.messageservice.domain.MessageHistory;
import com.athenhub.messageservice.domain.MessageHistoryRepository;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MessageSendService {

  private final MessageClient messageClient;
  private final MemberClient memberClient;

  private final MessageHistoryRepository messageHistoryRepository;

  public void send(UUID memberId, String message) {
    MemberInfo memberInfo = memberClient.getMember(memberId);

    boolean send = messageClient.send(memberInfo.slackId(), message);
    if (!send) {
      throw new IllegalStateException("현재 메세지를 보낼 수 없습니다. 잠시후 다시 시도해주세요.");
    }

    MessageHistory messageHistory = MessageHistory.create(memberId, memberInfo.slackId(), message);
    messageHistoryRepository.save(messageHistory);
  }
}
