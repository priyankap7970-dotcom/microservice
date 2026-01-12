package com.microservice2.controller;

import com.microservice2.client.MessageClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/ms2")
public class MicroService2Controller {
    @Autowired
    private MessageClient messageClient;

    //http://localhost:8082/api/v1/ms2/call
    @GetMapping("/call")
    public String getMessageFromMs1(){
        return messageClient.getMessage();
    }

}
