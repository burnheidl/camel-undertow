package com.dynatrace.stha.testapp.camelundertow.service2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//CHECKSTYLE:OFF
@SpringBootApplication
public class Service2Application {

    private String[] springArgs;

    /**
     * A main method to start this application.
     */
    public static void main(String[] args) {
        Service2Application service2 = new Service2Application();
        service2.configure("");
        service2.run();
    }

    public void configure(String config) {
        springArgs = new String[0];
    }

    public void run() {
        SpringApplication.run(Service2Application.class, springArgs);

    }
}
//CHECKSTYLE:ON