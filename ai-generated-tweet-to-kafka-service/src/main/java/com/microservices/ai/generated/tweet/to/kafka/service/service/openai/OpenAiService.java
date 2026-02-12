package com.microservices.ai.generated.tweet.to.kafka.service.service.openai;

import com.microservices.ai.generated.tweet.to.kafka.service.exception.AIGeneratedTweetToKafkaServiceException;
import com.microservices.ai.generated.tweet.to.kafka.service.service.AIService;
import org.springframework.stereotype.Service;

/**
 * Copyright (c) 2026
 * All rights reserved.
 *
 * @author Çağatay Çelimli
 */
@Service
public class OpenAiService implements AIService {
   @Override
   public String generateTweet() throws AIGeneratedTweetToKafkaServiceException {
      return "Aı Generated Service is working fine.";
   }
}
