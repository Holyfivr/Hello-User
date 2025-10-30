console.log("Adventure result script loaded.");
let results = document.getElementById("results");
if (results.innerHTML.includes("Defeat!")) {
    results.style.color = "red";
    console.log("Defeat detected, setting text color to red.");
    let deadHero = localStorage.getItem("storedAdventurer");
    localStorage.setItem(deadHero, "deadHero");
    localStorage.removeItem("storedAdventurer");    
}
else if (results.innerHTML.includes("Victory!")) {
    results.style.color = "green";
    console.log("Victory detected, setting text color to green.");
    localStorage.removeItem("storedAdventurer");
}
