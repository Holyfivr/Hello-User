package se.holyfivr.reg.registry.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import se.holyfivr.reg.registry.Member;




@Controller
public class ListController {

    @Value("${firebase.adminEmail}")
    private String adminEmail; // Läser in hårdkodad mail ifrån local fil som ej kan pushas till GitHub

    //TODO: ta bort när testat klart

    @Value("${firebase.adminPassword}")
    private String adminPassword; // Läser in hårdkodat lösenord ifrån local fil som ej kan pushas till GitHub



    private static List<Member> members = new ArrayList<>();

    // TestLista TODO: TA BORT NÄR KLAR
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
        model.addAttribute("firebaseEmail", adminEmail); // TODO: Ta bort när testat klart
        model.addAttribute("firebasePassword", adminPassword); //TODO: Ta bort när testat klart
        model.addAttribute("members", members);
        model.addAttribute("newMember", new Member(null, null));
        return "list";
    }

}
