package com.microservices.ai.generated.tweet.to.kafka.service.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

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

@Data
@ConfigurationProperties(prefix = "ai-generated-tweet-to-kafka-service")
public class AIGeneratedTweetToKafkaServiceConfigData {
    private List<String> streamingDataKeywords;
    private int schedulerDurationInSeconds;
    private String prompt;
    private String keywordsPlaceholder;
}
