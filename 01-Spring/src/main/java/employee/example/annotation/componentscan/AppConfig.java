package employee.example.annotation.componentscan;

// purpose of this class: only to provide configuration

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "employee.example.annotation.componentscan")
public class AppConfig {
}
