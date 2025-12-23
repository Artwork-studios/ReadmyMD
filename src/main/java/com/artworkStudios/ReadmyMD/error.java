package com.artworkStudios.ReadmyMD;

import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class error {
    @GetMapping("/error")
    public String template(Model model) { 
        return "error";
    }
}
