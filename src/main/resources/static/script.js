

// Rensar localStorage vid logout
const logoutBtn = document.getElementById("logoutBtn");
if (logoutBtn) {
  logoutBtn.addEventListener("click", (e) => {
    localStorage.removeItem("isLoggedIn");                 // tar bort inloggningsstatus
    localStorage.removeItem("idToken");                   // tar bort idToken
    window.location.href = "/logout";                    // reloadar sidan för att logga ut
  });
}



// Om token finns i localStorage men inte i session, återställ
(async () => {
  const storedToken = localStorage.getItem("idToken");
  if (storedToken) {
    try {
      await fetch("/auth/restore", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ idToken: storedToken }),
      });
    } catch (e) {
    }
  }
})();



document.addEventListener("DOMContentLoaded", () => {
  const loginButton = document.getElementById("loginBtn"); // Hitta login-knappen

  // Om användaren redan har token i localStorage
  const isLoggedIn = localStorage.getItem("isLoggedIn") == "true";  // Kontrollera inloggningsstatus
  if (isLoggedIn && loginButton) {                                  // Om inloggad, ändra knapp till "Admin"
    loginButton.textContent = "Admin";
    loginButton.addEventListener("click", () => (window.location.href = "/admin")); // Gå till admin-sidan
  } else if (loginButton) {
    loginButton.textContent = "Login"; // Annars visa "Login"
  }
});

// Sidebar och ikonhantering
let toggleBtn = document.getElementById("toggleBtn");
let sidebar = document.getElementById("sidebar");
let sidebarLinks = document.getElementById("sidebar-links");

// togglar sidebar, ändrar ikon baserat på sidebar-status och skärmstorlek, osv...
if (toggleBtn && sidebar && sidebarLinks) { 
  toggleBtn.addEventListener("click", () => {
    sidebar.classList.toggle("sidebar-open");
    sidebarLinks.classList.toggle("sidebar-links-open");

    const icon = toggleBtn.querySelector(".material-symbols-outlined");
    const smallScreen = window.innerWidth < 400;
    const isOpen = sidebar.classList.contains("sidebar-open");

    icon.textContent = smallScreen
      ? isOpen
        ? "keyboard_double_arrow_up"
        : "keyboard_double_arrow_down"
      : isOpen
        ? "keyboard_double_arrow_left"
        : "keyboard_double_arrow_right";
  });
}

// Stänger sidebar när en länk klickas
document.querySelectorAll(".sidebar-link").forEach((link) => {
  link.addEventListener("click", () => {
    sidebar.classList.remove("sidebar-open");
    sidebarLinks.classList.remove("sidebar-links-open");

    const icon = toggleBtn.querySelector(".material-symbols-outlined");
    const smallScreen = window.innerWidth < 400;
    const isOpen = sidebar.classList.contains("sidebar-open");

    icon.textContent = smallScreen
      ? isOpen
        ? "keyboard_double_arrow_up"
        : "keyboard_double_arrow_down"
      : isOpen
        ? "keyboard_double_arrow_left"
        : "keyboard_double_arrow_right";
  });
});


// Hanterar "hire" knapp klick i medlemslistan
document.addEventListener("DOMContentLoaded", () => {
  document.querySelectorAll(".hirebtn").forEach((btn) => {
    btn.addEventListener("click", () => {
      let goldCost;
      const row = btn.closest("tr");

      // variablarna nedan är bara uppdelade i två för att göra koden lite tydligare. 
      // hade lika gärna kunnat skriva document.getelementbyid(blabla).value = row.blablabla.... 
      // men tydligare vad som är vad såhär
      const heroId = document.getElementById("memberIdInput");
      heroId.value = btn.dataset.id;                                                      // skriver id till listan

      const heroName = document.getElementById("memberNameInput")
      heroName.value = row.querySelector(".memberName").textContent.trim();               // skrive namn till listan

      const heroClass = document.getElementById("memberClassInput");
      heroClass.value = row.querySelector(".memberClass").textContent.trim();             // skriver klass till listan

      let heroSkillForList = document.getElementById("memberExperienceInput");
      heroSkillForList.value = row.querySelector(".memberExperience").textContent.trim(); // skriver skillnivå till listan

      let heroSkill = document.getElementById("heroSkill");
      heroSkill.textContent = row.querySelector(".memberExperience").textContent.trim();  // skriver skillnivå till hire-modal




      switch (heroSkill.textContent) {      // Justerar priset på heron beroende på skillnivå
        case "Novice":
          goldCost = 3;
          break;
        case "Apprentice":
          goldCost = 5;
          break;
        case "Adept":
          goldCost = 7;
          break;
        case "Expert":
          goldCost = 9;
          break;
        case "Master":
          goldCost = 12;
          break;
        case "Legend":
          goldCost = 15;
          break;
      }
      localStorage.setItem("missionCost", goldCost);                   // sparar kostnad i localstorage (för att användas nedanför)  
      document.getElementById("goldCost").innerHTML = goldCost;       // skriver kostnad till hire-modal
      document.getElementById("goldCost").style.color = "gold";
      document.getElementById("goldCost").style.fontSizeAdjust = 1;





      // jag vet inte om jag bara är korkad,
      document.querySelectorAll(".heroName").forEach(e => {             // men jag lyckades inte få det att funka på något annat sätt
        e.textContent = heroName.value;                                // än att göra en funktion av den här.
        e.style.color = "cyan";
      });


    });
  });
});


// Sparar vald hero, monstertyp, guldinfo, heroInfo, i localstorage
// för att sedan användas för att modifiera existerande guld
// och meddelande på memorial sidan

document.addEventListener("DOMContentLoaded", () => {

  const hireButton = document.getElementById("startMission");
  if (hireButton) {
    hireButton.addEventListener("click", function (e) {

      let goldOwned = Number(localStorage.getItem("goldAmount")); // hämtar guldmängd från localstorage
      let goldCost = Number(localStorage.getItem("missionCost")); // hämtar kostnad för uppdrag från localstorage


      if (goldOwned < goldCost) {   // om användaren inte har tillräckligt med guld
        e.preventDefault();        // hindrar att den hoppar direkt till /adventure

        const hireModal = bootstrap.Modal.getInstance(document.getElementById("hireModal")); // hämtar existerande modal för hire
        if (hireModal) hireModal.hide();                                                    // och döljer den    
        const deniedModal = new bootstrap.Modal(document.getElementById("deniedModal"));   // skapar ny modal för nekat uppdrag
        deniedModal.show();                                                               // visar modal för nekat uppdrag
        return;

      } else {

        goldOwned -= goldCost;                                             // drar av kostnaden från ägarens guld
        localStorage.setItem("goldAmount", goldOwned);                    // sparar nya guldmängden i localstorage

        const goldDisplay = window.parent.document.querySelector(".goldValue");
        if (goldDisplay) goldDisplay.textContent = goldOwned;                     // uppdaterar guldmängden i home.html

        let heroId = document.getElementById("memberIdInput").value;
        let heroName = document.getElementById("memberNameInput").value;
        let heroInfo = heroName + heroId;
        if (!heroId) {
          return;
        }




        localStorage.setItem("storedAdventurer", heroInfo);  // Sparar hero i localStorage

        const selectedMonster = document.getElementById("monsterPick").value;
        if (selectedMonster) {
          localStorage.setItem("foughtMonster", selectedMonster); // sparar valt monster i localStorage
        }


      }
    });
  }
});

