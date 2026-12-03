package agrosmart_backend;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.env.MapPropertySource;

import java.util.Map;
import java.util.stream.Collectors;

@SpringBootApplication
public class AgrosmartBackendApplication {

	public static void main(String[] args) {

		Dotenv dotenv = Dotenv.configure()
				.directory(".")
				.ignoreIfMissing()
				.load();

		SpringApplication app =
				new SpringApplication(AgrosmartBackendApplication.class);

		Map<String, Object> envVariables = dotenv.entries()
				.stream()
				.collect(Collectors.toMap(
						entry -> entry.getKey(),
						entry -> (Object) entry.getValue()
				));

		app.addInitializers(context ->
				context.getEnvironment()
						.getPropertySources()
						.addFirst(new MapPropertySource(
								"dotenvProperties", envVariables
						))
		);

		app.run(args);
	}
}
