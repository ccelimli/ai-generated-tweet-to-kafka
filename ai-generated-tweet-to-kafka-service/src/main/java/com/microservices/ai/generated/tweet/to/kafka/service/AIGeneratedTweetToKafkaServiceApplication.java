package com.microservices.ai.generated.tweet.to.kafka.service;

import com.microservices.ai.generated.tweet.to.kafka.service.config.AIGeneratedTweetToKafkaServiceConfigData;
import com.microservices.ai.generated.tweet.to.kafka.service.init.StreamInitializer;
import com.microservices.ai.generated.tweet.to.kafka.service.runner.AIStreamRunner;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.TaskScheduler;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.time.Duration;
import java.time.temporal.ChronoUnit;

/**
 * Copyright
 * (c)
 * 2026
 * All
 * rights
 * reserved.
 *
 * @author Çağatay
 * Çelimli
 */
@SpringBootApplication
@Slf4j
@EnableScheduling
@ComponentScan(basePackages = "com.microservices")
@EnableConfigurationProperties(AIGeneratedTweetToKafkaServiceConfigData.class)
public class AIGeneratedTweetToKafkaServiceApplication implements CommandLineRunner {

   private final AIGeneratedTweetToKafkaServiceConfigData configData;
   private final StreamInitializer streamInitializer;
   private final AIStreamRunner aiStreamRunner;
   private final TaskScheduler taskScheduler;
   public AIGeneratedTweetToKafkaServiceApplication(
           AIGeneratedTweetToKafkaServiceConfigData configData,
           StreamInitializer streamInitializer, AIStreamRunner aiStreamRunner, TaskScheduler taskScheduler) {
      this.configData = configData;
      this.streamInitializer = streamInitializer;
      this.aiStreamRunner = aiStreamRunner;
      this.taskScheduler = taskScheduler;
   }

   public static void main(String[] args) {
      SpringApplication.run(AIGeneratedTweetToKafkaServiceApplication.class, args);
   }

   @Override
   public void run(String... args) throws Exception {
      log.info("Starting AI Generated Tweet To Kafka Service Application");
      boolean initResult = streamInitializer.init();
      if (!initResult) {
         taskScheduler.scheduleAtFixedRate(aiStreamRunner, Duration.of(configData.getSchedulerDurationInSeconds(), ChronoUnit.SECONDS));
      } else {
         log.error("Stream Initializer failed to initialize the streams! Not Starting to AI Stream Runner!");
      }
   }
}
