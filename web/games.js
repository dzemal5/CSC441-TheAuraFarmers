// Builds the Games list page. The games come from Supabase (see supabase.js).

// Platform tabs: each top-level platform lists its systems / stores
const PLATFORMS = {
    "Xbox": ["Xbox Series X|S", "Xbox One", "Xbox 360", "Original Xbox"],
    "PlayStation": ["PS5", "PS4", "PS3", "PS2", "PS Vita", "PSP"],
    "Nintendo": ["Switch", "Wii U", "Wii", "3DS", "GameCube"],
    "PC": ["Steam", "Epic Games", "Riot Games", "Battle.net", "EA app"]
};

// The games, filled in from Supabase when the page loads
let GAMES = [];

// The page elements we fill in
const platformButtons = document.querySelector("#platform-buttons");
const systemButtons = document.querySelector("#system-buttons");
const genreSelect = document.querySelector("#genre-select");
const swipeButton = document.querySelector("#swipe-button");
const listButton = document.querySelector("#list-button");
const gameStatus = document.querySelector("#game-status");
const gameList = document.querySelector("#game-list");

// What the visitor has picked so far
let selectedPlatform = "All";
let selectedSystem = "All";
let selectedGenre = "All";

// ---------- Platform and system buttons ----------

// Makes a row of buttons. The one named `selected` gets the "current" look.
// When one is clicked, `onPick` runs with its name.
function makeButtons(container, names, selected, onPick) {
    container.replaceChildren();
    for (const name of names) {
        const button = document.createElement("button");
        button.type = "button";
        button.textContent = name;
        if (name === selected) {
            button.classList.add("current");
        }
        button.addEventListener("click", function () {
            onPick(name);
        });
        container.appendChild(button);
    }
}

function showPlatformButtons() {
    const names = ["All"].concat(Object.keys(PLATFORMS));
    makeButtons(platformButtons, names, selectedPlatform, function (name) {
        selectedPlatform = name;
        selectedSystem = "All";
        showPlatformButtons();
        showSystemButtons();
        showGames();
    });
}

// The row under the platforms: Switch, Wii U, 3DS... (hidden on "All")
function showSystemButtons() {
    systemButtons.replaceChildren();
    if (selectedPlatform === "All") {
        return;
    }
    const names = ["All"].concat(PLATFORMS[selectedPlatform]);
    makeButtons(systemButtons, names, selectedSystem, function (name) {
        selectedSystem = name;
        showSystemButtons();
        showGames();
    });
}

// ---------- Genre dropdown ----------

function showGenreOptions() {
    const genres = [];
    for (const game of GAMES) {
        if (!genres.includes(game.genre)) {
            genres.push(game.genre);
        }
    }
    genres.sort();

    for (const genre of ["All"].concat(genres)) {
        const option = document.createElement("option");
        option.value = genre;
        option.textContent = genre === "All" ? "All genres" : genre;
        genreSelect.appendChild(option);
    }
}

genreSelect.addEventListener("change", function () {
    selectedGenre = genreSelect.value;
    showGames();
});

// ---------- The game cards ----------

// Does this game match what the visitor picked?
function matches(game) {
    if (selectedSystem !== "All") {
        if (!(game.platforms || []).includes(selectedSystem)) {
            return false;
        }
    } else if (selectedPlatform !== "All") {
        const systems = PLATFORMS[selectedPlatform];
        const onPlatform = (game.platforms || []).some(function (p) {
            return systems.includes(p);
        });
        if (!onPlatform) {
            return false;
        }
    }
    if (selectedGenre !== "All" && game.genre !== selectedGenre) {
        return false;
    }
    return true;
}

function makeCard(game) {
    const card = document.createElement("article");
    card.className = "game";
    card.tabIndex = 0;

    // Clicking (or pressing Enter on) a card opens its Details page
    function openDetails() {
        window.location.href = "details.html?id=" + encodeURIComponent(game.id);
    }
    card.addEventListener("click", openDetails);
    card.addEventListener("keydown", function (event) {
        if (event.key === "Enter") {
            openDetails();
        }
    });

    // The colored box on top. Hovering it shows the gameplay preview.
    const cover = document.createElement("div");
    cover.className = "cover";
    cover.style.background = game.color || "#444";

    const preview = document.createElement("div");
    preview.className = "preview";
    if (game.video) {
        const video = document.createElement("video");
        video.src = game.video;
        video.muted = true;
        video.loop = true;
        preview.appendChild(video);
        card.addEventListener("mouseenter", function () {
            video.play();
        });
        card.addEventListener("mouseleave", function () {
            video.pause();
        });
    } else {
        preview.textContent = "Gameplay preview";
    }
    cover.appendChild(preview);

    // The text under it
    const body = document.createElement("div");
    body.className = "game-body";

    const title = document.createElement("h3");
    title.textContent = game.title;
    const info = document.createElement("small");
    info.textContent = game.genre + " · " + game.year;
    const price = document.createElement("p");
    price.className = "price";
    price.textContent = game.price;
    const description = document.createElement("p");
    description.className = "description";
    description.textContent = game.description;
    const platforms = document.createElement("small");
    platforms.textContent = (game.platforms || []).join(" · ");

    body.append(title, info, price, description, platforms);
    card.append(cover, body);
    return card;
}

function showGames() {
    gameList.replaceChildren();
    let count = 0;
    for (const game of GAMES) {
        if (matches(game)) {
            gameList.appendChild(makeCard(game));
            count++;
        }
    }
    gameStatus.textContent = count ? count + " games" : "No games match that filter yet.";
}

// ---------- Swipe or list ----------

function setView(view) {
    gameList.className = "game-list " + view;
    swipeButton.classList.toggle("current", view === "swipe");
    listButton.classList.toggle("current", view === "list");
    localStorage.setItem("view", view);
}

swipeButton.addEventListener("click", function () {
    setView("swipe");
});
listButton.addEventListener("click", function () {
    setView("list");
});

// ---------- Start ----------

async function start() {
    setView(localStorage.getItem("view") === "list" ? "list" : "swipe");
    gameStatus.textContent = "Loading games...";
    try {
        GAMES = await getGames();
    } catch (error) {
        gameStatus.textContent = "Could not load games: " + error.message;
        return;
    }
    showPlatformButtons();
    showSystemButtons();
    showGenreOptions();
    showGames();
}

start();
