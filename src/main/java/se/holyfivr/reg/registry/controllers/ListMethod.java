package se.holyfivr.reg.registry.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestTemplate;
import se.holyfivr.reg.registry.Member;


/*
 * Denna metoden läser av listan från firebase och används i sin tur av både memorialcontroller.java och listcontroller.java
 * DRY
 */

public class ListMethod {
    private static final String DATABASE_URL = "https://member-registry-default-rtdb.europe-west1.firebasedatabase.app/members.json";
    private static final RestTemplate HTTP = new RestTemplate();

    @Value("${firebase.adminEmail}")
    private String adminEmail; // Läser in hårdkodad mail ifrån local fil som ej kan pushas till GitHub
    

    public static List<Member> list(){
        
        List<Member> membersList = new ArrayList<>(); // Lista för att lagra hämtade medlemmar i

        try {
            @SuppressWarnings("unchecked")
            Map<String, Object> response = HTTP.getForObject(DATABASE_URL, Map.class); // Hämtar medlemmar från firebase databasen

            if (response != null) {                                                    // Kollar så att svaret inte är null
                for (Map.Entry<String, Object> member : response.entrySet()) {        // Loopar igenom varje medlem i svaret
                    Object value = member.getValue();                                // Hämtar värdet för varje medlem
                    if (value instanceof Map) {
                        @SuppressWarnings("unchecked")
                        Map<String, Object> memberMap = (Map<String, Object>) value;                          // Castar värdet till en map
                        String memberID = memberMap.getOrDefault("memberID", member.getKey()).toString();         // Hämtar personnummer eller använder nyckeln som fallback
                        String name = memberMap.getOrDefault("name", "").toString();                // Hämtar namn
                        String heroClass = memberMap.getOrDefault("heroClass", "").toString();     // Hämtar klass
                        String experience = memberMap.getOrDefault("experience", "").toString();  // Hämtar erfarenhet
                        membersList.add(new Member(name, heroClass, experience, memberID));                       // Lägger till medlemmen i listan
                    }
                }
            }
        } catch (Exception e) {
            System.err.println(e.getStackTrace());
        }

        return membersList;
    }


}
