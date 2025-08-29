package com.helpvictory.modules.hello.service;

import com.helpvictory.modules.hello.mapper.HelloMapper;
import com.helpvictory.modules.hello.model.Hello;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class HelloService {
    private final HelloMapper helloMapper;
    public HelloService(HelloMapper helloMapper) {
        this.helloMapper = helloMapper;
    }
    public List<Hello> list() { return helloMapper.findAll(); }
    public Hello create(String message) {
        Hello h = new Hello();
        h.setMessage(message);
        h.setCreatedAt(LocalDateTime.now());
        helloMapper.insert(h);
        return h;
    }
}
