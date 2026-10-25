package com.ashutosh.orderAndInventorySystem;

import com.ashutosh.orderAndInventorySystem.model.User;
import com.ashutosh.orderAndInventorySystem.repo.UserRepo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(properties = {
		"spring.datasource.url=jdbc:h2:mem:auth-integration;DB_CLOSE_DELAY=-1",
		"spring.datasource.driver-class-name=org.h2.Driver",
		"spring.datasource.username=sa",
		"spring.datasource.password=",
		"spring.jpa.hibernate.ddl-auto=create-drop",
		"jwt.secret=bUs2P6gtNC2xLlKV0Yo/hPgBRr3RKExz24iVXNqCcGE="
})
@AutoConfigureMockMvc
class OrderAndProductSystemApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private UserRepo userRepo;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Test
	void contextLoads() {
	}

	@Test
	void loginWithValidCredentialsReturnsJwt() throws Exception {
		String username = "login-test-user";
		String password = "correct-password";

		userRepo.findByUsername(username).ifPresent(userRepo::delete);
		userRepo.save(new User(
				username,
				"Test",
				"User",
				User.Type.User,
				passwordEncoder.encode(password)
		));

		mockMvc.perform(post("/auth/login")
				.contentType(MediaType.APPLICATION_JSON)
				.content("""
						{"username":"login-test-user","password":"correct-password"}
						"""))
				.andExpect(status().isOk())
				.andExpect(content().string(org.hamcrest.Matchers.matchesRegex(
						"^[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+\\.[A-Za-z0-9_-]+$")));
	}
}
