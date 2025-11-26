package com.amagana.smartLibrary;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

@SpringBootTest
class SmartLibraryApplicationTests {

	@Test
	void contextLoads() {
        ApplicationModules modules = ApplicationModules.of(SmartLibraryApplication.class);
        modules.verify();
        new Documenter(modules).writeDocumentation();
    }

}
