package com.artworkStudios.ReadmyMD;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class main {
    

    @GetMapping("/home")
    public String template(Model model) { 
        System.out.println("Hello!");
        basicIO io;
        try {
            io = new basicIO();
            List<String> lString = io.listAllFiles();
            model.addAttribute("files", lString);


        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return "main";
    }

@PostMapping("/save/{file}")
public String save(@PathVariable String file, @RequestBody Map<String, String> body) { 
    basicIO io;
    try {
        io = new basicIO();
        String content = body.get("content"); // get the Markdown content from JSON
        io.save(file, content);
        return "success";
    } catch (IOException e) {
        e.printStackTrace();
        return "error";
    }
}


    @GetMapping("/load/{file}")
    @ResponseBody
    public String load(Model model, @PathVariable String file) { 
        basicIO io;
        try {
            io = new basicIO();
            return io.load(file);
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return "error";
        }
    }

    @GetMapping("/list")
    @ResponseBody
    public List<String> list(Model model) { 
        basicIO io;
        try {
            io = new basicIO();
            return io.listAllFiles();
        } catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
            return List.of();
            // TODO sleep
        }
    }
}
