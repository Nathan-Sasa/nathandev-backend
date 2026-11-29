package com.nathdev.nathandev.test.controller;

import com.nathdev.nathandev.common.exceptions.classes.NotAllowedException;
import com.nathdev.nathandev.common.exceptions.classes.ResourceNotFoundException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping
    public String test() {
        throw new NotAllowedException("Votre permission ne suffit pas à consulter ces ressource");
    }
}
