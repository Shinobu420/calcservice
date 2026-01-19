package de.hsrm.mi.devops.calcservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.retry.annotation.EnableRetry;

@EnableRetry
@SpringBootApplication
public class CalcserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CalcserviceApplication.class, args);
    }

}
