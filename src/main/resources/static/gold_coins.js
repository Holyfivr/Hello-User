
let startingGold = 40; // Behöver egentligen inte assigna, men gör ändå för lättläslighet i koden.

// Kollar efter klassen goldValue
const goldValue = document.querySelector(".goldValue");

// kollar om value goldAmount finns i localstorage
const goldAmount = localStorage.getItem("goldAmount");

// om det inte finns något i localstorage så läggs det till startvärde av 10 guld
if (goldAmount == null) {
    goldValue.textContent = startingGold;
    localStorage.setItem("goldAmount", startingGold)
} else {
	goldValue.textContent = goldAmount; // annars hämtas det värde som finns i localstorage
}
