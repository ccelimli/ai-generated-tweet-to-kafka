package com.microservices.ai.generated.tweet.to.kafka.service.runner;

import com.microservices.ai.generated.tweet.to.kafka.service.service.AIService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Copyright
 * (c)
 * 2026
 * All
 * rights
 * reserved.
 *
 * @author Çağatay
 *     Çelimli
 */

@Slf4j
@Component
public class AIStreamRunner implements Runnable{

    private final AIService aiService;

   public AIStreamRunner(AIService aiService) {
      this.aiService = aiService;
   }

   @Override
    public void run() {
        String generatedTweet=aiService.generateTweet();
        log.info("Generated tweet: {}", generatedTweet);
    }
}
