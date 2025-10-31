
// När sidan har laddat klart
document.addEventListener("DOMContentLoaded", () => {

    // Hitta alla rader i tabellen som har en dold .memberId
    const idElementList = document.querySelectorAll(".memberId");

    // Gå igenom varje hjälterad
    idElementList.forEach((idElement) => {
        const row = idElement.closest("tr");                 // raden där hero-informationen står
        const activeRowName = row.querySelector(".memberName"); // hittar hero namn
        const activeRowMonster = row.querySelector(".foughtMonster"); // monstret som dödade heron

        // namn och id
        let heroName = activeRowName.textContent.trim();
        let heroId = idElement.textContent.trim();

        // Skapa nyckeln för localStorage
        const heroKey = heroName + heroId;

        // Hämta status och monster från localStorage
        const heroStatus = localStorage.getItem(heroKey);
        const killedBy = localStorage.getItem(heroKey + "_killer");

        // Om hjälten är död – visa raden och skriv ut monstret
        if (heroStatus == "deadHero") {
            row.style.display = "table-row";
            if (activeRowMonster) {
                activeRowMonster.textContent = killedBy;
            }
            
        } else { // Om hjälten lever – dölj raden
            row.style.display = "none";
        }
    });
});
