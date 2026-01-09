package com.ruoyi.smartpart.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/smartpart")
public class TestSamrtPartController{


    @GetMapping("/test")
    public String test() {
        return "test";
    }

}
