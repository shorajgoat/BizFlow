package com.himal.jewellery;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
@org.springframework.test.context.TestPropertySource(properties = {
	"jwt.secret=test-secret-key-that-is-at-least-256-bits-long-for-jwt-signing",
	"spring.flyway.enabled=false",
	"spring.datasource.url=jdbc:h2:mem:jewellery;MODE=PostgreSQL;DB_CLOSE_DELAY=-1",
	"spring.datasource.driver-class-name=org.h2.Driver",
	"spring.jpa.hibernate.ddl-auto=create-drop"
})
class JewelleryApplicationTests {

	@Test
	void contextLoads() {
	}

}
