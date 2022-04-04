package com.dynatrace.stha.testapp.camelundertow.service2;

import com.google.common.base.Splitter;
import com.google.common.primitives.Ints;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

//CHECKSTYLE:OFF
@SpringBootApplication
public class Service2Application {

    static int port = -1;
    static String url = "http://localhost/";

    /**
     * A main method to start this application.
     */
    public static void main(String[] args) {
        Service2Application service2 = new Service2Application();
        service2.configure("port=7070&url=http://localhost:8080/");
        service2.run();
    }

    public void configure(String config) {
        System.out.println("config: " + config);
        Map<String, String> split = Splitter.on('&').withKeyValueSeparator('=').split(config);
        if(split.containsKey("url")){
            url = split.get("url");
        }
        if(split.containsKey("port")){
            port = Ints.tryParse(split.get("port"));
        }
    }

    public void run() {
        SpringApplication.run(Service2Application.class);

    }
}
//CHECKSTYLE:ON