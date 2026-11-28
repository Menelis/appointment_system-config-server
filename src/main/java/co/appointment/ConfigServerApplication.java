package co.appointment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@SuppressWarnings({"HideUtilityClassConstructor"})
@EnableConfigServer
public class ConfigServerApplication {

    static void main(final String[] args) {
        SpringApplication.run(ConfigServerApplication.class, args);
    }
}
