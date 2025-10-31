package se.holyfivr.reg.registry.adventure;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import se.holyfivr.reg.registry.controllers.ListMethod;

@Controller
public class MemorialController {

    //skickar listan till memorial sidan
    @GetMapping("/memorial")
    public String getMemorial(Model model) {
            model.addAttribute("members", ListMethod.list()); 
        return "memorial";
    }
}
