package com.helpvictory.modules.hello.controller;

import com.helpvictory.common.ApiResponse;
import com.helpvictory.modules.hello.model.Hello;
import com.helpvictory.modules.hello.service.HelloService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hello")
public class HelloController {
    private final HelloService helloService;
    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping
    public ApiResponse<List<Hello>> list() {
        return ApiResponse.ok(helloService.list());
    }

    @PostMapping
    public ApiResponse<Hello> create(@RequestParam String message) {
        return ApiResponse.ok(helloService.create(message));
    }

    @io.swagger.v3.oas.annotations.Operation(summary = "Hello World")
    @GetMapping("/hello-world")
    public com.helpvictory.common.ApiResponse<String> helloWorld() {
        return com.helpvictory.common.ApiResponse.ok("Hello, World!");
    }



}
