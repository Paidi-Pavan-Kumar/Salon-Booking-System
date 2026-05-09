package com.pavsol.Salon.Service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/testing")
    public String HomeServiceHandler() {
        return "Salon service for salon system";
    }
}
