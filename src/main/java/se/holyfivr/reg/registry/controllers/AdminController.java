package se.holyfivr.reg.registry.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import se.holyfivr.reg.registry.Member;

import java.util.HashMap;
import java.util.Map;

/**
 * Jag har enbart använt firebase med JS tidigare, vilket jag upplevde mycket enklare.
 * I hindsight kanske jag kunnat använda ett smidigare alternativ för databashantering.
 */
@Controller
public class AdminController {

  
    //Constants med firebase api och databasens url
    private static final String API_KEY = "AIzaSyDKjj-2Gfnb6vNAiTe9n6q5S34jtm99lGo";     
    private static final String DATABASE_URL = "https://member-registry-default-rtdb.europe-west1.firebasedatabase.app";

    private final RestTemplate http = new RestTemplate(); 

    // Lägger till medlem
    @PostMapping("/members")
    public String addMember(@ModelAttribute Member member,
                            @RequestParam("firebaseEmail") String firebaseEmail,            // Tar emot email från formuläret
                            @RequestParam("firebasePassword") String firebasePassword) {   // Tar emot lösenord från formuläret

        String authUrl = "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + API_KEY; // URL för autentisering
        Map<String, Object> signIn = new HashMap<>();            // Skapar en map för inloggningsdata
        signIn.put("email", firebaseEmail);                
        signIn.put("password", firebasePassword);          
        signIn.put("returnSecureToken", true);      // Begär en säker token vid inloggning

        try {

            @SuppressWarnings("unchecked") // ignorerar unchecked cast varning för map (Enbart för att sonarlint inte ska klaga)
            Map<String, Object> authResponse = http.postForObject(authUrl, signIn, Map.class); // Loggar in och får token            
            String idToken; 
            if (authResponse != null) {                                 // Kollar så att svaret inte är null
                idToken = (String) authResponse.get("idToken");     // Hämta idToken från svaret
            } else {
                idToken = null;
            }

            String memberId = member.getSsn();                                                      // Använder personnummer som ID för medlemmen
            String writeUrl = DATABASE_URL + "/members/" + memberId + ".json?auth=" + idToken;      // Bygger URL för att skriva till databasen
            http.put(writeUrl, member);                                                             // Skriver medlemmen till databasen

        } catch (RestClientException e) {
            System.err.println("Error adding member: " + e.getMessage());
        }

        return "redirect:/list"; 
    }

}
