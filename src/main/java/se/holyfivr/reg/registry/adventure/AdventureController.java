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
  
    @PostMapping("/list/adventure")
    public String postAdventure(@ModelAttribute Member hero, 
                                @RequestParam("action") String enemy) {

        diceRoll = random.nextInt(100) + 1; // Slå en tärning mellan 1-100
        monsterRoll = random.nextInt(100) + 1; // Slå en tärning mellan 1-100

        try {
            // Sätter DC baserat på monstertyp
            switch (enemy) {
                case "wolf"     -> difficultyClass = 10;
                case "goblin"   -> difficultyClass = 20;
                case "orc"      -> difficultyClass = 30;
                case "troll"    -> difficultyClass = 40;
                case "giant"    -> difficultyClass = 50;
                case "dragon"   -> difficultyClass = 65;
                default         -> difficultyClass = 0;
            }

            // sätter bonus på tärningskast baserat på hero-nivå
            switch (hero.getExperience()) {
                case "Novice"       -> diceBonus = 10;
                case "Apprentice"   -> diceBonus = 15;
                case "Adept"        -> diceBonus = 20;
                case "Expert"       -> diceBonus = 30;
                case "Master"       -> diceBonus = 40;
                case "Legend"       -> diceBonus = 50;
                default             -> diceBonus = 0;
            }

            // om hero total > monstrets totala --> vinst                                                                            
            if ((diceRoll + diceBonus) >= (monsterRoll + difficultyClass)) {
                isVictorious = true;
            } else {
                isVictorious = false;
            }

            monsterFinalRoll = monsterRoll + difficultyClass;    // spara monstrets totala
            finalRoll = diceRoll + diceBonus;                   // spara hero total

        } catch (RestClientException e) {
            System.err.println("Error during adventure: " + e.getMessage());
        }

        // skickar vidare till adventure-sidan med resultat
        return "redirect:/adventure?victory=" + isVictorious +
               "&memberId=" + hero.getId() +
               "&heroName=" + hero.getName();
    }

    // Tar emot resultatet av äventyret
    @GetMapping("/adventure")
    public String getAdventureResult(@RequestParam("victory") boolean victory,
                                     @RequestParam("heroName") String heroName,
                                     Model model) {

        String heroResult = String.format("Hero    : %d (d100: %d + bonus: %d)", finalRoll, diceRoll, diceBonus);

        String monsterResult = String.format("Monster : %d (d100: %d + DC: %d)", monsterFinalRoll, monsterRoll, difficultyClass);

        String win = heroName + " defeated the monster! <br> " + heroResult + "<br>" + monsterResult + "<br>";

        String lose = heroName + " was defeated by the monster... <br> " + heroResult + "<br>" + monsterResult + "<br>"
                + "<br>" + "... At least you don't have to pay their fee.";

        if (victory) {
            model.addAttribute("resultText", win);
        } else {
            model.addAttribute("resultText", lose);
        }

        return "adventure";
    }
}
