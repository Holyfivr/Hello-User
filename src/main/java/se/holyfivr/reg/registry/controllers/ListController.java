package se.holyfivr.reg.registry.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;

import se.holyfivr.reg.registry.Member;

@Controller
public class ListController {
    private static final String DATABASE_URL = "https://member-registry-default-rtdb.europe-west1.firebasedatabase.app/members.json";
    private static final RestTemplate HTTP = new RestTemplate();

    @Value("${firebase.adminEmail}")
    private String adminEmail; // Läser in hårdkodad mail ifrån local fil som ej kan pushas till GitHub

    // TODO: ta bort när testat klart

    @Value("${firebase.adminPassword}")
    private String adminPassword; // Läser in hårdkodat lösenord ifrån local fil som ej kan pushas till GitHub

    
    @GetMapping("/list") 
    public String listMembers(Model model) { // metod för att lista medlemmar

        List<Member> membersList = new ArrayList<>(); // Lista för att lagra hämtade medlemmar i

        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> response = HTTP.getForObject(DATABASE_URL, Map.class); // Hämtar medlemmar från firebase databasen

            if (response != null) {                                                   // Kollar så att svaret inte är null
                for (Map.Entry<String, Object> member : response.entrySet()) {        // Loopar igenom varje medlem i svaret
                    Object value = member.getValue();                                // Hämtar värdet för varje medlem
                    if (value instanceof Map) {
                        @SuppressWarnings("unchecked")
                        Map<String, Object> memberMap = (Map<String, Object>) value;                          // Castar värdet till en map
                        String memberID = memberMap.getOrDefault("memberID", member.getKey()).toString();           // Hämtar personnummer eller använder nyckeln som fallback
                        String name = memberMap.getOrDefault("name", "").toString();       // Hämtar namn
                        String heroClass = memberMap.getOrDefault("heroClass", "").toString();    // Hämtar klass
                        String experience = memberMap.getOrDefault("experience", "").toString(); // Hämtar erfarenhet
                        membersList.add(new Member(name, heroClass, experience, memberID));                            // Lägger till medlemmen i listan
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error reading members: " + e.getMessage());
        }

        model.addAttribute("firebaseEmail", adminEmail); // TODO: Ta bort när testat klart
        model.addAttribute("firebasePassword", adminPassword); // TODO: Ta bort när testat klart
        model.addAttribute("members", membersList); // Lägger till listan av medlemmar i modellen för att kunna användas i list.html
        
        return "list";
    }
}
