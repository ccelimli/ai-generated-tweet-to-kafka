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
public class Message {
   private String role;
   private List<Content> content;
}

