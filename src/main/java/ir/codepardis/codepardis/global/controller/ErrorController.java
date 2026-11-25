package ir.codepardis.codepardis.global.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ErrorController {

    @GetMapping("/errors/under-construction")
    public String underConstruction() {
        return "errors/under-construction";
    }
}