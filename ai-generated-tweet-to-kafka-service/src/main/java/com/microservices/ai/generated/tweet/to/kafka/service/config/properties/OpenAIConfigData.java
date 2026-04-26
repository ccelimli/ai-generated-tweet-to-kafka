package com.microservices.ai.generated.tweet.to.kafka.service.config.properties;

import lombok.Data;

import java.util.List;

/**
 * Copyright (c) 2026
 * All rights reserved.
 *
 * @author Çağatay Çelimli
 */
@Data
public class OpenAIConfigData {
   private String url;
   private String apiKey;
   private String contentType;
   private String model;
   private Integer maxCompletionTokens;
   private Double temperature;
   private List<Message> messages;
}
