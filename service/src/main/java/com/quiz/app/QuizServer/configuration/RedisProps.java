package com.quiz.app.QuizServer.configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RedisProps {
    private int port;
    private String host;

    public RedisProps(@Value("${spring.redis.host}") String host,
                      @Value("${spring.redis.port}") int port) {
        this.host = host;
        this.port = port;
    }

    public int getPort() {
        return port;
    }

    public String getHost() {
        return host;
    }
}
