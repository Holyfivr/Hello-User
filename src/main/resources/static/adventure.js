
let results = document.getElementById("results");



if (results.innerHTML.includes("Defeat!")) { // vid förlust
    results.style.color = "red";

    const deadHero = localStorage.getItem("storedAdventurer");
    const monster = localStorage.getItem("foughtMonster");

    if (deadHero) {
        localStorage.setItem(deadHero, "deadHero");             // markerar som död
        localStorage.setItem(deadHero + "_killer", monster);   // sparar vilket monster som dödade
    }

    // ta bort temporär data
    localStorage.removeItem("storedAdventurer");
    localStorage.removeItem("foughtMonster");
}



else if (results.innerHTML.includes("Victory!")) { // vid vinst
    results.style.color = "green";
    localStorage.removeItem("storedAdventurer"); // ta bort temporär data

    let newGoldValue = Number(localStorage.getItem("goldAmount"));

    // belöning baserat på monster typ
    switch ((localStorage.getItem("foughtMonster")).toLowerCase()) {
        case "wolf": newGoldValue += 10; break;
        case "goblin": newGoldValue += 14; break;
        case "orc": newGoldValue += 18; break;
        case "troll": newGoldValue += 24; break;
        case "giant": newGoldValue += 30; break;
        case "dragon": newGoldValue += 40; break;
    }

    // spara nya guldmängden
    localStorage.setItem("goldAmount", newGoldValue);

    // uppdatera guldmängden i home.html efter en kort fördröjning (det krånglade om jag inte hade fördröjning här)
    setTimeout(() => {
        let goldDisplay = window.parent.document.querySelector(".goldValue");
        if (goldDisplay) goldDisplay.textContent = newGoldValue;
    }, 200);
}
