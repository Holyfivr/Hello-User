let btn = document.getElementById("toggleBtn");
let sidebar = document.getElementById("sidebar");
let sidebarLinks = document.getElementById("sidebar-links");


// Funktion för att toggla sidebar och ändra ikon på knappen
if (btn && sidebar && sidebarLinks) {
    btn.addEventListener("click", () => {
        sidebar.classList.toggle("sidebar-open");
        sidebarLinks.classList.toggle("sidebar-links-open");
        console.log("Clicked toggle button");

        if (sidebar.classList.contains("sidebar-open")) {
            if (window.innerWidth < 400) {
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_up";
            } else {
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_left";
            }
        } else {
            if (window.innerWidth < 400) {
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_down";
            } else {
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_right";
            }
        }
    });
}

// Stänger sidebar när en länk klickas (och ändrar ikon på knappen)
document.querySelectorAll(".sidebar-link").forEach(function(element) {
    element.addEventListener("click", function() {
        document.getElementById("sidebar").classList.remove("sidebar-open");
        document.getElementById("sidebar-links").classList.remove("sidebar-links-open");

                if (sidebar.classList.contains("sidebar-open")) {
            if (window.innerWidth < 400) {
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_up";
            } else {
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_left";
            }
        } else {
            if (window.innerWidth < 400) {
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_down";
            } else {
                btn.querySelector(".material-symbols-outlined").textContent = "keyboard_double_arrow_right";
            }
        }
    });
});

