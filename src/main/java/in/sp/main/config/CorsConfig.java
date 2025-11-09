package in.sp.main.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
/**
 * Global CORS configuration to allow the Angular frontend 
 * (running on localhost:4200) to communicate with the Spring Boot backend.
 */
@Configuration
public class CorsConfig {
	

    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Apply this configuration to all endpoints
                .allowedOrigins("http://localhost:4200") // The specific origin of your Angular app
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Allow necessary HTTP methods
                .allowedHeaders("*") // Allow all headers
                .allowCredentials(true); // Allow cookies/authentication headers
    }

}
