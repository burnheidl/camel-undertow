package com.dynatrace.stha.testapp.camelundertow.service2;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class Service1Route extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        from("undertow:http://0.0.0.0:"+Service2Application.port+"/service1").routeId("service1").streamCaching()
                .log(" Service1 request: ${body}")
                .bean(MyCustomService.class, "doLog()")
                .delay(simple("${random(1000,2000)}"))
                .to("undertow:" + Service2Application.url)
                ;

    }

}
