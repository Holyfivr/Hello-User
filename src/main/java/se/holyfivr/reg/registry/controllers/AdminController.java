package se.holyfivr.reg.registry.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;


import se.holyfivr.reg.registry.Member;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Jag har enbart använt firebase med JS tidigare, vilket jag upplevde mycket
 * enklare.
 * I hindsight kanske jag kunnat använda ett smidigare alternativ för
 * databashantering.
 */
@Controller
public class AdminController {

    // Constants med firebase api och databasens url
    private static final String API_KEY = "AIzaSyDKjj-2Gfnb6vNAiTe9n6q5S34jtm99lGo";
    private static final String DATABASE_URL = "https://member-registry-default-rtdb.europe-west1.firebasedatabase.app";
    private static final RestTemplate HTTP = new RestTemplate();


    // KANSKE ERSÄTTER METOD LÄNGRE NER SOM VISAR MEDLEMMAR. TODO: TA BORT???
/* 
    @GetMapping("/admin")
    public String getAdmin() {
        return "admin";
    }
      */

    // Lägger till medlem
    @PostMapping("/admin")
    public String addMember(@ModelAttribute Member member,
            @RequestParam("firebaseEmail") String firebaseEmail, // Tar emot email från formuläret
            @RequestParam("firebasePassword") String firebasePassword) { // Tar emot lösenord från formuläret

        String authUrl = "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + API_KEY; // URL
                                                                                                                 // för
                                                                                                                 // autentisering
        Map<String, Object> signIn = new HashMap<>(); // Skapar en map för inloggningsdata
        signIn.put("email", firebaseEmail);
        signIn.put("password", firebasePassword);
        signIn.put("returnSecureToken", true); // Begär en säker token vid inloggning

        try {

            @SuppressWarnings("unchecked") // ignorerar unchecked cast varning för map (Enbart för att sonarlint inte
                                           // ska klaga)
            Map<String, Object> authResponse = HTTP.postForObject(authUrl, signIn, Map.class); // Loggar in och får
                                                                                               // token
            String idToken;
            if (authResponse != null) { // Kollar så att svaret inte är null
                idToken = (String) authResponse.get("idToken"); // Hämta idToken från svaret
            } else {
                idToken = null;
            }

            LocalDateTime now = LocalDateTime.now();
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
            System.out.println("now");
            System.out.println(now);
            String memberId = now.format(formatter); // Skapar unikt id baserat på datum och tid medlemmen skapades
            String writeUrl = DATABASE_URL + "/members/" + memberId + ".json?auth=" + idToken; // Bygger URL för att
                                                                                               // skriva till databasen
            HTTP.put(writeUrl, member); // Skriver medlemmen till databasen

        } catch (RestClientException e) {
            System.err.println("Error adding member: " + e.getMessage());
        }

        return "redirect:/admin";
    }


    // KANSKE TILLFÄLLIG ? GÖR SÅ LISTAN KAN VISAS ÄVEN PÅ ADMIN SIDAN TODO: TA BORT???
    @Value("${firebase.adminEmail}")
    private String adminEmail; // Läser in hårdkodad mail ifrån local fil som ej kan pushas till GitHub

    // TODO: ta bort när testat klart

    @Value("${firebase.adminPassword}")
    private String adminPassword; // Läser in hårdkodat lösenord ifrån local fil som ej kan pushas till GitHub

    @GetMapping("/admin") 
    public String getAdmin(Model model) { // metod för att lista medlemmar

        List<Member> membersList = new ArrayList<>(); // Lista för att lagra hämtade medlemmar i

        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> response = HTTP.getForObject(DATABASE_URL + "/members.json", Map.class); // Hämtar medlemmar från firebase databasen

            if (response != null) {                                                   // Kollar så att svaret inte är null
                for (Map.Entry<String, Object> member : response.entrySet()) {        // Loopar igenom varje medlem i svaret
                    Object value = member.getValue();                                // Hämtar värdet för varje medlem
                    if (value instanceof Map) {
                        @SuppressWarnings("unchecked")
                        Map<String, Object> memberMap = (Map<String, Object>) value;                          // Castar värdet till en map
                        String id = memberMap.getOrDefault("id", member.getKey()).toString();                   // id
                        String name = memberMap.getOrDefault("name", "").toString();                // Hämtar namn
                        String heroClass = memberMap.getOrDefault("heroClass", "").toString();     // Hämtar klass
                        String experience = memberMap.getOrDefault("experience", "").toString(); // Hämtar herostyrka
                        membersList.add(new Member(name, heroClass, experience, id));                            // Lägger till medlemmen i listan
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("Error reading members: " + e.getMessage());
        }

        model.addAttribute("firebaseEmail", adminEmail); // TODO: Ta bort när testat klart
        model.addAttribute("firebasePassword", adminPassword); // TODO: Ta bort när testat klart
        model.addAttribute("members", membersList); // Lägger till listan av medlemmar i modellen för att kunna användas i list.html
        return "admin";
    }


    @DeleteMapping("/admin/{id}")
    public String deleteMember(@PathVariable("id") String memberId) {
        String deleteUrl = DATABASE_URL + "/members/" + memberId + ".json"; // Bygger URL för att ta bort heroen

        try {
            HTTP.delete(deleteUrl); // Tar bort heroen från databasen
        } catch (RestClientException e) {
            System.err.println("Error deleting hero: " + e.getMessage());
        }

        return "redirect:/admin";
    }




}
