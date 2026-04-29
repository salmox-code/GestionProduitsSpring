package ma.ensah.gestion.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class TestController {
    
    @GetMapping("/ping")
    @ResponseBody
    public String ping() {
        return "OK - Spring MVC fonctionne !";
    }
}