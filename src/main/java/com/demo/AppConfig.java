package com.demo;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.demo")
public class AppConfig {
    // No manual bean definitions needed.
    // @ComponentScan tells Spring to scan "com.demo" package
    // and register all classes annotated with @Component as beans.
}
