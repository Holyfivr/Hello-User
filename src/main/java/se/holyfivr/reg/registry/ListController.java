package se.holyfivr.reg.registry;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class ListController {

    @GetMapping("/?")
    public String getMember(Model model) {
        return "?";
    }
    


}
