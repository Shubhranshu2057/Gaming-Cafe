package com.gamingcafe.gamingcafe;

import com.gamingcafe.gamingcafe.Repos.AccountRepo;
import com.gamingcafe.gamingcafe.entites.AccountEntites;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GamingcafeApplication {

	public static void main(String[] args) {
		SpringApplication.run(GamingcafeApplication.class, args);
	}

	@Bean
	CommandLineRunner createTestUser(AccountRepo accountRepo) {
		return args -> {
			// Only create the user if "admin" doesn't already exist in the database
			if (accountRepo.findByusername("admin1").isEmpty()) {
				AccountEntites testUser = new AccountEntites();
				testUser.setUsername("admin1");
				testUser.setPassword("1234");
                testUser.setRole("User");
				testUser.setFaieldattemptes(0);
				testUser.setEmail("example@gmail.com");
				accountRepo.save(testUser);

				System.out.println("✅ Trial user created: admin / 1234");
			}
		};
	}
}