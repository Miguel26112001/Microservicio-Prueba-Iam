package pe.edu.upc.iam.iam_platform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class IamPlatformApplication {

	public static void main(String[] args) {
		SpringApplication.run(IamPlatformApplication.class, args);
	}

}
