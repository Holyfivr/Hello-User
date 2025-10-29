// Innehåller funktioner för inloggning, sidebar-animation, och ikonhantering


// funktion som kontrollerar om användaren är inloggad som admin och i så fall ändrar login-knappen så att man inte promptas efter lösenord
document.addEventListener("DOMContentLoaded", async () => { // Väntar tills DOM är laddad
  try {
    const response = await fetch("/auth/status");  // kollar efter aktiv session på servern via logincontroller
    const isLoggedIn = await response.json();     // förväntar sig ett boolean värde från servern

    const loginButton = document.querySelector('[data-bs-target="#loginModal"]'); 

    if (isLoggedIn) { 
      
      // Ändra knappen till "Admin panel" istället för "Login" om session id är giltigt som admin
      loginButton.textContent = "Admin Panel";
      loginButton.addEventListener("click", () => { 
        window.location.href = "/admin";                // navigerar direkt till admin sidan istället för att öppna modalen
      });
    } else { // Annars 
            // behåll login-knappen som den är
      loginButton.textContent = "Login";
    }
  } catch (error) {
    console.error("Could not check login status:", error); 
  }
});


let btn = document.getElementById("toggleBtn"); 
let sidebar = document.getElementById("sidebar");
let sidebarLinks = document.getElementById("sidebar-links");

// Funktion för att toggla sidebar och ändra ikon på knappen
if (btn && sidebar && sidebarLinks) {
    btn.addEventListener("click", () => {
        sidebar.classList.toggle("sidebar-open");
        sidebarLinks.classList.toggle("sidebar-links-open");
        console.log("Clicked toggle button");
        
        if (sidebar.classList.contains("sidebar-open")) {                                                       // Om sidebar är öppen
            if (window.innerWidth < 400) {                                                                     // Och skärmbredd är mindre än 400px
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_up";     // Ändra ikon till pil uppåt
            } else {                                                                                         // om skärmbredd är större än 400px                                        
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_left"; // Ändra ikon till pil vänster
            }
        } else {                                                                                                 // Om sidebar är stängd
            if (window.innerWidth < 400) {                                                                      // och skärmbredd är mindre än 400px
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_down";    // ändra ikon till pil nedåt
            } else {                                                                                          // om skärmbredd är större än 400px
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_right"; // ändra ikon till pil höger
            }
        }
    });
}

// Stänger sidebar när en länk klickas (och ändrar ikon på knappen)
document.querySelectorAll(".sidebar-link").forEach(function(element) {                      // Lägg till event listener för varje länk
    element.addEventListener("click", function() {                                         // När en länk klickas
        document.getElementById("sidebar").classList.remove("sidebar-open");              // stäng sidebar
        document.getElementById("sidebar-links").classList.remove("sidebar-links-open"); // stäng länk-diven
        
        if (sidebar.classList.contains("sidebar-open")) {                                                       // Om sidebar är öppen
            if (window.innerWidth < 400) {                                                                     // Och skärmbredd är mindre än 400px
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_up";     // ändra ikon till pil uppåt
            } else {                                                                                         // om skärmbredd är större än 400px
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_left"; // ändra ikon till pil vänster
            }
        } else {                                                                                                 // Om sidebar är stängd
            if (window.innerWidth < 400) {                                                                      // och skärmbredd är mindre än 400px
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_down";    // ändra ikon till pil nedåt
            } else {                                                                                          // om skärmbredd är större än 400px                                                        
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_right"; // ändra ikon till pil höger
            }
        }
    });
});



