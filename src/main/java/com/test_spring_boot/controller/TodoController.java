package com.test_spring_boot.controller;

import com.test_spring_boot.service.TodoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TodoController {
    @Autowired
    TodoService todoService;
    @GetMapping
    public String hello(){
        todoService.testingSave_SaveAndFlush();
        return "Hello world";
    }
}
