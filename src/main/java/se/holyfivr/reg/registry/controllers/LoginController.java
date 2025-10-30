package se.holyfivr.reg.registry.controllers;

import java.util.HashMap;
import java.util.Map;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import jakarta.servlet.http.HttpSession;

/**
 * LoginController
 *
 * Hanterar enkel inloggning mot Firebase.
 * Vid lyckad inloggning sparas idToken i både session och localStorage (via JS).
 */
@Controller
public class LoginController {

    private static final String API_KEY = "AIzaSyDKjj-2Gfnb6vNAiTe9n6q5S34jtm99lGo";
    private static final RestTemplate HTTP = new RestTemplate();
    private static final String ADMIN_EMAIL = "admin@blackhand.se";
    private static final String ID_TOKEN = "idToken";

    @GetMapping("/login") // redirectar till admin 
    public String showLogin() {
        return "redirect:/admin";
    }

    // hanterar inloggning och sparar idToken i session
    @PostMapping("/login")
    @ResponseBody           // tillåter att metoden returnerar ren text/HTML istället för en vy
    public String login(@RequestParam("password") String password, HttpSession session) {
        String authUrl = "https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key=" + API_KEY; // Firebase auth url

        Map<String, Object> signIn = new HashMap<>();        // skapar objekt för inloggningsdata
        signIn.put("email", ADMIN_EMAIL);               // hårdkodad admin email
        signIn.put("password", password);              // lösenord från formulär
        signIn.put("returnSecureToken", true);  // begär id-token i svaret

        try {
            @SuppressWarnings("unchecked") // tystar sonarlint som klagar på "type safety"
            Map<String, Object> authResponse = HTTP.postForObject(authUrl, signIn, Map.class);  // skickar inloggningsdata till Firebase
            if (authResponse != null && authResponse.get(ID_TOKEN) != null) {                  // ser till att Firebase-svaret innehåller giltig idToken
                String idToken = (String) authResponse.get(ID_TOKEN);                         // hämtar idToken från svaret
                session.setAttribute("fireBaseIdToken", idToken);                            // sparar idToken i session

                // skickar inbäddad JS som sparar token i localStorage och laddar /admin
                return "<script>localStorage.setItem('idToken', '" + idToken + "');" +
                       "localStorage.setItem('isLoggedIn','true');" +
                       "window.location.href='/admin';</script>";
            }
        } catch (RestClientException e) {
            System.err.println("Login error: " + e.getMessage());
        }

        return "<script>alert('Wrong password');window.location.href='/list';</script>"; // felmeddelande och redirect vid misslyckad inloggning. förhindrar redirect loop
    }

    @PostMapping("/auth/restore") // återställer session från localStorage vid siduppdatering
    @ResponseBody
    public boolean restoreSession(@RequestBody Map<String, String> body, HttpSession session) { 
        String idToken = body.get(ID_TOKEN);                                                    // hämtar idToken från localStorage
        if (idToken != null && !idToken.isEmpty()) {                                           // kollar så att token finns
            session.setAttribute("fireBaseIdToken", idToken);                                 // sparar idToken i session       
            return true;
        }
        return false;
    }

    

}
