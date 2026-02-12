package com.my.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {

    // @Autowired
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("message",
                "안녕하세요.");
        return "index";
    }
}
