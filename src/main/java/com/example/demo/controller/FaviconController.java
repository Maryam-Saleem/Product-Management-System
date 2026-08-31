package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class FaviconController {

    @GetMapping("/favicon.ico")
    @ResponseBody
    public void disableFavicon() {
        // Intercepts the root favicon request and returns an empty 200 OK response.
        // This stops the browser from searching your static files and prevents
        // your GlobalExceptionHandler from throwing a 500 error.
    }
}
