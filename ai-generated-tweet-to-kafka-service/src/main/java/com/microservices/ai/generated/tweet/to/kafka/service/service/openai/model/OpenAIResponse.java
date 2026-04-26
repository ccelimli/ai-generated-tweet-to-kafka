package com.microservices.ai.generated.tweet.to.kafka.service.service.openai.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Copyright (c) 2026
 * All rights reserved.
 *
 * @author Çağatay Çelimli
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OpenAIResponse {
   private List<Choice> choiceList;



   @Data
   public static class Choice{
      private Message message;
   }

   @Data
   public static class Message{
      private String content;
   }
}
