package com.sk.app.thymeleafspringweb;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api")
public class EngineController {
    
    @GetMapping("/show")
    public String getPage() {
        return "page";
    }
}
