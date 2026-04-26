package com.microservices.ai.generated.tweet.to.kafka.service.service.openai.model;

import com.microservices.ai.generated.tweet.to.kafka.service.config.properties.Message;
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
public class OpenAIRequest {
   private String model;
   private List<Message> messages;
   private int maxCompletionTokens;
   private double temperature;

   @Data
   @Builder
   public static class Message {
      private String role;
      private List<Content> contents;
   }

   @Data
   @Builder
   public static class Content{
      private String type;
      private String text;
   }
}

