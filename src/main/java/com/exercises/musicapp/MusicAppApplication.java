package com.exercises.musicapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@SpringBootApplication
public class MusicAppApplication {

	private static final Logger logger = LoggerFactory.getLogger(MusicAppApplication.class);

	public static void main(String[] args) {
		logger.info("Starting the MusicApp application 222...");

		SpringApplication.run(MusicAppApplication.class, args);
		logger.info("Music App is running... 333");
	}

}
