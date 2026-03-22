package com.don.test.demo.controller;

import com.don.test.demo.exception.ChannelException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
public class TestController {

    @GetMapping("/test")
    public String test(@RequestParam String exception) throws Exception {
        switch (exception.toLowerCase()) {
            case "channel":
                throw new ChannelException("channel exception");
            case "io":
                throw new IOException("io exception");
            case "runtime":
                throw new RuntimeException("runtime exception");
            case "base":
                throw new Exception("base exception");
            default:
                return "exception is not thrown";
        }
    }
}
