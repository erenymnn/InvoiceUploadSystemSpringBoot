package com.erenyaman.Starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication
@EntityScan(basePackages = {"com.erenyaman.entites"})
@EnableJpaRepositories
public class InvoiceUploadSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(InvoiceUploadSystemApplication.class, args);
    }

}
