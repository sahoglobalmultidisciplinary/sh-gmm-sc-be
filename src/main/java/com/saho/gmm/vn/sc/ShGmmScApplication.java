package com.saho.gmm.vn.sc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = {"com.saho.gmm.vn.sc.repository"})
@ConfigurationPropertiesScan
public class ShGmmScApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShGmmScApplication.class, args);
    }
}
