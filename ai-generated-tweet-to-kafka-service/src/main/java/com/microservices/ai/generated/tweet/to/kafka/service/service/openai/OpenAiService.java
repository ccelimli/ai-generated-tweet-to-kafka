package com.microservices.ai.generated.tweet.to.kafka.service.service.openai;

import com.microservices.ai.generated.tweet.to.kafka.service.config.AIGeneratedTweetToKafkaServiceConfigData;
import com.microservices.ai.generated.tweet.to.kafka.service.exception.AIGeneratedTweetToKafkaServiceException;
import com.microservices.ai.generated.tweet.to.kafka.service.service.AIService;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

/**
 * Copyright (c) 2026
 * All rights reserved.
 *
 * @author Çağatay Çelimli
 */
@Service
public class OpenAiService implements AIService {

   private final AIGeneratedTweetToKafkaServiceConfigData configData;
   private final ObjectMapper objectMapper;

   public OpenAiService(AIGeneratedTweetToKafkaServiceConfigData configData, ObjectMapper objectMapper) {
      this.configData = configData;
      this.objectMapper = objectMapper;
   }

   @Override
   public String generateTweet() throws AIGeneratedTweetToKafkaServiceException {
      return "Aı Generated Service is working fine.";
   }
}
