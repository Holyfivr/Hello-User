package se.holyfivr.reg.registry.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class ListController {


    @GetMapping("/list") 
    public String listMembers(Model model) { // metod för att lista medlemmar
        model.addAttribute("members", ListMethod.list()); // Lägger till listan av medlemmar i modellen för att kunna användas i list.html   
        return "list";
    }
}
