package br.edu.ifrs.sgc.grebechi.lab6;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String hello(){
        return "Olá, Mundo do SCM ADS Osório!";
    }
}
