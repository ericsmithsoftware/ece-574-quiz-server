package com.quiz.app.QuizServer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import redis.embedded.RedisServer;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import java.io.IOException;

@SpringBootApplication
public class QuizServerApplication {

	private RedisServer redisServer;

	@Value("${spring.redis.port}")
	int port;

	public static void main(String[] args) {
		SpringApplication.run(QuizServerApplication.class, args);
	}

	@PostConstruct
	public void startRedis() throws IOException {
		redisServer  = new RedisServer(port);
		redisServer.start();
	}

	@PreDestroy
	public void stopRedis(){
		redisServer.stop();
	}
}
