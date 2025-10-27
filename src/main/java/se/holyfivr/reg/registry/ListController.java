package se.holyfivr.reg.registry;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;




@Controller
public class ListController {

    private static List<Member> members = new ArrayList<>();

    static {
        members.add(new Member("Joel", "Joel@template.list"));
        members.add(new Member("Jonna", "Jonna@template.list"));
        members.add(new Member("Arvid", "Arvid@template.list"));
    }

    @PostMapping("/new-member")
    public String newMember(@RequestParam("name") String name, @RequestParam("email") String email) {
        members.add(new Member(name, email));
        return "redirect:/list";
    }
    

    @GetMapping("/list")
    public String getMember(Model model) {
        model.addAttribute("members", members);
        model.addAttribute("newMember", new Member(null, null));
        return "list";
    }
    


}
