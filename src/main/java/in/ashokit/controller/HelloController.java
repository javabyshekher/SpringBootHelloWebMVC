package in.ashokit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloController {

    @GetMapping(value = "/hello")
    public String sayHello(@RequestParam(name="user")String name, Model model) {
        name = name.toUpperCase();
        model.addAttribute("user", name);
        return "home";
    }
}
