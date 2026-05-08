package com.github.thiagogarbazza.pocs.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.core.env.AbstractEnvironment;
import org.springframework.data.envers.repository.config.EnableEnversRepositories;
import org.springframework.data.envers.repository.support.EnversRevisionRepositoryFactoryBean;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
@ComponentScan(basePackages = {"com.github.thiagogarbazza.pocs"})
@EnableJpaRepositories(basePackages = {"com.github.thiagogarbazza.pocs"})
@EnableEnversRepositories(basePackages = {"com.github.thiagogarbazza.pocs"})
public class SimulatorApplication {

    public static void main(String[] args) {
        if (System.getProperty(AbstractEnvironment.ACTIVE_PROFILES_PROPERTY_NAME) == null) {
            System.setProperty(AbstractEnvironment.ACTIVE_PROFILES_PROPERTY_NAME, "job, local");
        }

        final ConfigurableApplicationContext configurableApplicationContext = new SpringApplicationBuilder()
                .sources(SimulatorApplication.class)
                .build()
                .run(args);

        int exit = SpringApplication.exit(configurableApplicationContext);
        System.exit(exit);
    }

}
