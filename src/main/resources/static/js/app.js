const grid = document.getElementById("franchiseGrid");
const message = document.getElementById("franchiseMessage");
const status = document.getElementById("serverStatus");

async function loadFranchises() {
  message.textContent = "Loading franchises…";
  grid.innerHTML = "";
  try {
    const response = await fetch("/api/franchises");
    if (!response.ok) throw new Error(`API returned ${response.status}`);
    const franchises = await response.json();
    status.textContent = "● Backend connected";
    status.style.color = "#80e0ae";
    if (!franchises.length) {
      message.textContent = "No franchises found. Check the franchises table in Supabase.";
      return;
    }
    message.textContent = `${franchises.length} franchises loaded from Supabase.`;
    franchises.forEach(team => {
      const card = document.createElement("article");
      card.className = "card";
      const badge = document.createElement("div");
      badge.className = "badge";
      badge.style.backgroundColor = team.primaryColor || "#34445f";
      badge.textContent = team.shortName || "IPL";
      const info = document.createElement("div");
      const name = document.createElement("h3");
      name.textContent = team.name;
      const city = document.createElement("p");
      city.textContent = team.homeCity || "Home city not set";
      info.append(name, city);
      card.append(badge, info);
      grid.append(card);
    });
  } catch (error) {
    status.textContent = "● Backend unavailable";
    status.style.color = "#ff7180";
    message.textContent = `Could not load franchises: ${error.message}. Make sure Spring Boot is running.`;
  }
}
document.getElementById("refreshButton").addEventListener("click", loadFranchises);
loadFranchises();
