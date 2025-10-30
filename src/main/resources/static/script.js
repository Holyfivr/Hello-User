// Innehåller sidebar, login-hantering och ikonuppdatering

// Rensar localStorage vid logout
const logoutBtn = document.getElementById("logoutBtn");
if (logoutBtn) {
  logoutBtn.addEventListener("click", (e) => {
    localStorage.clear();                                 // rensar tokens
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
      console.log("Session restored on server.");
    } catch (e) {
      console.error("Could not restore session:", e);
    }
  }
})();



document.addEventListener("DOMContentLoaded", () => {
  const loginButton = document.querySelector('[data-bs-target="#loginModal"]'); 

  // Om användaren redan har token i localStorage
  const isLoggedIn = localStorage.getItem("isLoggedIn") === "true";  // Kontrollera inloggningsstatus
  if (isLoggedIn && loginButton) {                                  // Om inloggad, ändra knapp till "Admin"
    loginButton.textContent = "Admin";
    loginButton.addEventListener("click", () => (window.location.href = "/admin")); // Gå till admin-sidan
  } else if (loginButton) {
    loginButton.textContent = "Login"; // Annars visa "Login"
  }
});

// Sidebar och ikonhantering
// ändrar ikon baserat på sidebar-status och skärmstorlek, osv...
let btn = document.getElementById("toggleBtn");
let sidebar = document.getElementById("sidebar");
let sidebarLinks = document.getElementById("sidebar-links");

if (btn && sidebar && sidebarLinks) {
  btn.addEventListener("click", () => {
    sidebar.classList.toggle("sidebar-open");
    sidebarLinks.classList.toggle("sidebar-links-open");

    const icon = btn.querySelector(".material-symbols-outlined");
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

    const icon = btn.querySelector(".material-symbols-outlined");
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
