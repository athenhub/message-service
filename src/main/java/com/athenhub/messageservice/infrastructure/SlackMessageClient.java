package com.athenhub.messageservice.infrastructure;

import com.athenhub.messageservice.application.MessageClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class SlackMessageClient implements MessageClient {

  @Value("${slack.bot.token}")
  private String slackBotToken;

  @Override
  public boolean send(String receiverId, String message) {

    RestClient client = RestClient.builder().baseUrl("https://slack.com/api").build();

    // Channel ID 처리 S
    ResponseEntity<JsonNode> response =
        client
            .post()
            .uri("/conversations.open")
            .header("Authorization", "Bearer " + slackBotToken)
            .contentType(MediaType.APPLICATION_JSON)
            .body(Map.of("users", receiverId))
            .retrieve()
            .toEntity(JsonNode.class);
    JsonNode node = response.getBody();

    if (!response.getStatusCode().is2xxSuccessful()
        || node.get("ok") == null
        || !node.get("ok").toString().equals("true")) {
      return false;
    }

    String channelId = node.get("channel").get("id").textValue();
    // Channel ID 처리 E

    // 메세지 발송 처리 S
    response =
        client
            .post()
            .uri("/chat.postMessage")
            .header("Authorization", "Bearer " + slackBotToken)
            .body(Map.of("channel", channelId, "text", message, "as_user", true))
            .contentType(MediaType.APPLICATION_JSON)
            .retrieve()
            .toEntity(JsonNode.class);

    return response.getStatusCode().is2xxSuccessful()
        && node.get("ok") != null
        && node.get("ok").toString().equals("true");
    // 메세지 발송 처리 E
  }
}
