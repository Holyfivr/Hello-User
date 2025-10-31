package se.holyfivr.reg.registry.adventure;

import java.util.Random;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;
import org.springframework.ui.Model;
import se.holyfivr.reg.registry.Member;

@Controller
public class AdventureController {

    private boolean isVictorious;

    private final Random random = new Random();

    private int finalRoll;
    private int monsterFinalRoll;
    private int diceRoll;
    private int monsterRoll;
    private int difficultyClass;
    private int diceBonus;
    private String monster;

    @PostMapping("/list/adventure")
    public String postAdventure(@ModelAttribute Member hero,
                                @RequestParam("action") String enemy) {

        diceRoll = random.nextInt(100) + 1;     // Slå en tärning mellan 1–100
        monsterRoll = random.nextInt(100) + 1;  // Slå en tärning mellan 1–100

        try {
            // Sätter DC baserat på monstertyp
            switch (enemy) {
                case "wolf" -> {
                    difficultyClass = 10;
                    monster = "Wolves";
                }
                case "goblin" -> {
                    difficultyClass = 20;
                    monster = "Goblins";
                }
                case "orc" -> {
                    difficultyClass = 30;
                    monster = "Orcs";
                }
                case "troll" -> {
                    difficultyClass = 40;
                    monster = "Troll";
                }
                case "giant" -> {
                    difficultyClass = 50;
                    monster = "Giant";
                }
                case "dragon" -> {
                    difficultyClass = 65;
                    monster = "Dragon";
                }
                default -> difficultyClass = 0;
            }

            // Sätter bonus på tärningskast baserat på hero-nivå
            switch (hero.getExperience()) {
                case "Novice" -> diceBonus = 10;
                case "Apprentice" -> diceBonus = 15;
                case "Adept" -> diceBonus = 20;
                case "Expert" -> diceBonus = 30;
                case "Master" -> diceBonus = 40;
                case "Legend" -> diceBonus = 50;
                default -> diceBonus = 0;
            }

            // Bestämmer om hjälten vinner eller förlorar
            isVictorious = (diceRoll + diceBonus) >= (monsterRoll + difficultyClass);

            monsterFinalRoll = monsterRoll + difficultyClass;  // monstrets totala
            finalRoll = diceRoll + diceBonus;                  // hjälten totala

        } catch (RestClientException e) {
            System.err.println("Error during adventure roll: " + e.getMessage());
        }

        // Skickar vidare till adventure-sidan med resultat
        return "redirect:/adventure?victory=" + isVictorious +
               "&memberId=" + hero.getId() +
               "&heroName=" + hero.getName();
    }

    // Tar emot resultatet av äventyret och visar det
    @GetMapping("/adventure")
    public String getAdventureResult(@RequestParam("victory") boolean victory,
                                     @RequestParam("heroName") String heroName,
                                     Model model) {

        String heroResult = String.format(
            "%s rolled : %d (d100: %d + bonus: %d)",
            heroName, finalRoll, diceRoll, diceBonus
        );

        String monsterResult = String.format(
            "%s rolled : %d (d100: %d + DC: %d)",
            monster, monsterFinalRoll, monsterRoll, difficultyClass
        );

        String win = "Victory! <br><br> " + heroName + " defeated the " + monster +
                     "! <br> " + heroResult + "<br>" + monsterResult + "<br>";

        String lose = "Defeat! <br><br> " + heroName + " was defeated by the " + monster +
                      "... <br> " + heroResult + "<br>" + monsterResult;

        model.addAttribute("resultText", victory ? win : lose);

        return "adventure";
    }
}
