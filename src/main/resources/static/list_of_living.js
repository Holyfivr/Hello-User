// Kollar localstorage efter döda heroes och döljer dem i listan när den laddas.
document.addEventListener("DOMContentLoaded", () => {
  document.querySelectorAll(".hirebtn").forEach((btn) => {
    const row = btn.closest("tr");
    const heroName = row.querySelector(".memberName").textContent.trim();
    const heroId = btn.dataset.id;
    const heroInfo = heroName + heroId;
    if (localStorage.getItem(heroInfo)) {
      row.style.display = "none"; 
    }
  });
});
