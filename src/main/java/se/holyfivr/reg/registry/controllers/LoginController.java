package se.holyfivr.reg.registry.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

    // Firebase API. kan vara offentlig eftersom databasen är skyddad med auth
    private static final String API_KEY = "AIzaSyDKjj-2Gfnb6vNAiTe9n6q5S34jtm99lGo";  
    private static final RestTemplate HTTP = new RestTemplate(); // HTTP klient för att göra requests

    private String adminEmail = "admin@blackhand.se"; // Läser in hårdkodad mail. När man loggar in promptas man enbart
                                                      // efter lösenord

    @GetMapping("/login")
    public String showLogin() {
        return "redirect:/admin"; // redirectar till admin sidan
    }

    @PostMapping("/login")
    public String login(@RequestParam("password") String password, HttpSession session) { // metod för att logga in
        String authUrl = "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + API_KEY; // Firebase auth url

        Map<String, Object> signIn = new HashMap<>();                    // Skapar en map för att skicka med email och lösenord
        signIn.put("email", adminEmail);                            // Använder hårdkodad email
        signIn.put("password", password);                          // Lösenord från formuläret
        signIn.put("returnSecureToken", true);              // Begär secure token

        try {
            @SuppressWarnings("unchecked")  //Tyst sonarlint...
            Map<String, Object> authResponse = HTTP.postForObject(authUrl, signIn, Map.class); // Skickar inloggningsrequest till firebase
            if (authResponse != null) {
                String idToken = (String) authResponse.get("idToken");                   // Hämtar idToken från svaret
                String refreshToken = (String) authResponse.get("refreshToken");        // Hämtar refreshToken från svaret

                // Spara i session
                session.setAttribute("fireBaseIdToken", idToken);              // Sparar idToken i session
                session.setAttribute("fireBaseRefreshToken", refreshToken);   // Sparar refreshToken i session
                return "redirect:/admin";
            }
        } catch (RestClientException e) {
            System.err.println("Login error: " + e.getMessage());
        }
 
        return "redirect:/login?error";  // Redirectar tillbaka till login sidan med felmeddelande
    }

    @GetMapping("/auth/status")
    @ResponseBody
    public boolean checkAuthStatus(HttpSession session) {                     // Metod för att kolla om användaren är inloggad
        String idToken = (String) session.getAttribute("fireBaseIdToken");   // Hämtar idToken från session
        return idToken != null;                                             // true = inloggad, false = ej inloggad
    }
}
