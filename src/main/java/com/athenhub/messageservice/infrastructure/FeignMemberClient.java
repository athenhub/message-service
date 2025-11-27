package com.athenhub.messageservice.infrastructure;

import com.athenhub.messageservice.application.MemberClient;
import com.athenhub.messageservice.application.dto.MemberInfo;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class FeignMemberClient implements MemberClient {

  @Override
  public MemberInfo getMember(UUID memberId) {
    return new MemberInfo(memberId, "U09VBQ1PBAP");
  }
}
