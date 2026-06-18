package net.hackyourfuture.backend.week6.postify;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Profile;

/**
 * <code>@Profile("it")</code> forces spring context to load <code>application-it.properties</code> instead of the main
 * <code>application.properties</code> file with data sources that are not available.
 */
@SpringBootTest
@Profile("it")
class PostifyApplicationTests {

	@Test
	void contextLoads() {
	}

}
