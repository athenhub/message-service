package com.athenhub.messageservice.application;

public interface MessageClient {

  boolean send(String receiverId, String message);
}
