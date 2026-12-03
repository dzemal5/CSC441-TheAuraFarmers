// Details page: reads ?id= from the address, then asks Supabase for just that game.

const detailStatus = document.querySelector("#game-status");

async function start() {
    const id = new URLSearchParams(window.location.search).get("id");
    if (!id) {
        detailStatus.textContent = "No game selected.";
        return;
    }

    let game;
    try {
        game = await getGame(id);
    } catch (error) {
        detailStatus.textContent = "Could not load game: " + error.message;
        return;
    }
    if (!game) {
        detailStatus.textContent = "Game not found.";
        return;
    }

    document.title = game.title + " · The Aura Farmers";
    document.querySelector("#game-title").textContent = game.title;
    document.querySelector("#game-info").textContent = game.genre + " · " + game.year;
    document.querySelector("#game-price").textContent = game.price;
    document.querySelector("#game-description").textContent = game.description;
    document.querySelector("#game-platforms").textContent = (game.platforms || []).join(" · ");
    document.querySelector("#game-details").style.borderLeftColor = game.color || "#444";
    document.querySelector("#game-details").hidden = false;
    detailStatus.textContent = "";
}

start();
