package com.athenhub.messageservice.application;

import com.athenhub.messageservice.application.dto.MemberInfo;
import java.util.UUID;

public interface MemberClient {

  MemberInfo getMember(UUID memberId);
}
