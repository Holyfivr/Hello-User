package se.holyfivr.reg.registry.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import jakarta.servlet.http.HttpSession;
import se.holyfivr.reg.registry.Member;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Jag har enbart använt firebase med JS tidigare, vilket jag upplevde mycket enklare.
 * I hindsight kanske jag kunnat använda ett smidigare alternativ för databashantering.
 */
@Controller
public class AdminController {

    //konstanter för att slippa upprepning i koden
    private static final String DATABASE_URL = "https://member-registry-default-rtdb.europe-west1.firebasedatabase.app";
    private static final RestTemplate HTTP = new RestTemplate();
    private static final String ID_TOKEN = "fireBaseIdToken";
    private static final String REDIRECT_LOGIN = "redirect:/login";

    // Lägger till medlem
   @PostMapping("/admin")
public String addMember(@ModelAttribute Member member, HttpSession session) {
    String idToken = (String) session.getAttribute(ID_TOKEN);
    if (idToken == null) {
        System.err.println("User not logged in, redirecting to /login");
        return REDIRECT_LOGIN;                                                 // redirect om användaren inte är inloggad
    }
    LocalDateTime now = LocalDateTime.now();
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMddHHmmss"); // Formaterar datum och tid för unikt ID
    String memberId = now.format(formatter);                                            // baserat på tidpunkt som karaktären skapades
    String writeUrl = DATABASE_URL + "/members/" + memberId + ".json?auth=" + idToken; // URL för att lägga till karaktär

    try {
        HTTP.put(writeUrl, member);                                                 // Skickar put till Firebase
        System.out.println("Added member: " + member.getName()); //bara för debug
    } catch (RestClientException e) {
        System.err.println("Error adding member: " + e.getMessage()); 
    }
    return "redirect:/admin";
}
    @Value("${firebase.adminEmail}") // Läser in hårdkodad mail ifrån local fil som ej kan pushas till GitHub
    private String adminEmail;      // På detta sätt slipper man slå in användare när man ska logga in
                                   // och promptas enbart efter ett lösenord       
                             
    @GetMapping("/admin")
public String getAdmin(Model model, HttpSession session) { // metod för att visa admin-sidan

    String idToken = (String) session.getAttribute(ID_TOKEN); // Hämtar idToken från sessionen
    if (idToken == null) {
        System.err.println("Access denied: not logged in"); // Kollar om användaren är inloggad
        return REDIRECT_LOGIN;
    }

    List<Member> membersList = new ArrayList<>(); // Lista för att lagra hämtade medlemmar i

    try {
        @SuppressWarnings("unchecked")
        Map<String, Object> response = HTTP.getForObject(DATABASE_URL + "/members.json?auth=" + idToken, Map.class); // Hämtar medlemmar från firebase databasen
        if (response != null) {
            for (Map.Entry<String, Object> member : response.entrySet()) {               // Loopar igenom varje medlem i svaret
                Object value = member.getValue();                                       // Hämtar värdet för varje medlem
                if (value instanceof Map) {                                           
                    @SuppressWarnings("unchecked")
                    Map<String, Object> memberMap = (Map<String, Object>) value;      
                    String id = memberMap.getOrDefault("id", member.getKey()).toString();                    // Hämtar id eller använder nyckeln som fallback
                    String name = memberMap.getOrDefault("name", "").toString();               // Hämtar namn
                    String heroClass = memberMap.getOrDefault("heroClass", "").toString();    // Hämtar klass
                    String experience = memberMap.getOrDefault("experience", "").toString(); // Hämtar skillnivå
                    membersList.add(new Member(name, heroClass, experience, id));                            // Lägger till medlemmen i listan
                }
            }
        }
    } catch (Exception e) {
        System.err.println("Error reading members: " + e.getMessage());
    }

    model.addAttribute("members", membersList);
    return "admin";
}


@DeleteMapping("/admin/{id}")
public String deleteMember(@PathVariable("id") String memberId, HttpSession session) { // metod för att ta bort medlem

    String idToken = (String) session.getAttribute(ID_TOKEN);            // Hämtar token
    if (idToken == null) {                                              // redirect om användaren inte är inloggad
        System.err.println("User not logged in.");
        return REDIRECT_LOGIN;
    }

    String deleteUrl = DATABASE_URL + "/members/" + memberId + ".json?auth=" + idToken; // URL för att ta bort medlem

    try {
        HTTP.delete(deleteUrl);        // Skickar deleteförfrågan till Firebase
    } catch (RestClientException e) {
        System.err.println("Error deleting member: " + e.getMessage());
    }

    return "redirect:/admin";
}


@GetMapping("/logout")
public String logout(HttpSession session) {  // metod för att logga ut
    session.invalidate();                   // Rensar sessiondata
    return "redirect:/list";               // tillbaka till list-sidan efter logout
}

}
