package com.sriCode.sriCart;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class})
public class SriCartApplication {

	public static void main(String[] args) {
		//To set the Username and password as Admin in the System Environment
		Dotenv dotenv = Dotenv.configure().directory("./").ignoreIfMalformed().ignoreIfMissing().load();
		if(dotenv.get("DB_URL") != null) {
			System.setProperty("DB_URL", dotenv.get("DB_URL"));
		}
		if(dotenv.get("DB_USER") != null) {
			System.setProperty("DB_URL", dotenv.get("DB_USER"));
		}
		if(dotenv.get("DB_PASS") != null) {
			System.setProperty("DB_URL", dotenv.get("DB_PASS"));
		}

		SpringApplication.run(SriCartApplication.class, args);
	}

}
