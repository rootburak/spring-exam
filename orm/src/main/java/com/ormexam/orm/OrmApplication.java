package com.ormexam.orm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EntityScan(basePackages = { "com.ormexam" })
@ComponentScan(basePackages = { "com.ormexam" })
@EnableJpaRepositories(basePackages = { "com.ormexam" })
public class OrmApplication {

  public static void main(String[] args) {
    SpringApplication.run(OrmApplication.class, args);
  }

}
