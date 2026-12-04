// Builds the Games list page. The games come from Supabase (see supabase.js).

// The games, filled in from Supabase when the page loads
let GAMES = [];

// The page elements we fill in
const platformButtons = document.querySelector("#platform-buttons");
const genreSelect = document.querySelector("#genre-select");
const swipeButton = document.querySelector("#swipe-button");
const listButton = document.querySelector("#list-button");
const gameStatus = document.querySelector("#game-status");
const gameList = document.querySelector("#game-list");

// What the visitor has picked so far
let selectedPlatform = "All";
let selectedGenre = "All";

// ---------- Platform buttons ----------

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
    const names = ["All"].concat(PLATFORMS);
    makeButtons(platformButtons, names, selectedPlatform, function (name) {
        selectedPlatform = name;
        showPlatformButtons();
        showGames();
    });
}

// ---------- Genre dropdown ----------

// "Sandbox, Survival" becomes ["Sandbox", "Survival"]
function genresOf(game) {
    return game.genre.split(", ");
}

function showGenreOptions() {
    const genres = [];
    for (const game of GAMES) {
        for (const genre of genresOf(game)) {
            if (!genres.includes(genre)) {
                genres.push(genre);
            }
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
    if (selectedPlatform !== "All" && game.platform !== selectedPlatform) {
        return false;
    }
    if (selectedGenre !== "All" && !genresOf(game).includes(selectedGenre)) {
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

    // The cover art on top
    const cover = document.createElement("img");
    cover.className = "cover";
    cover.alt = game.title + " cover";
    // A broken link leaves a plain box with the title instead of a broken icon
    cover.addEventListener("error", function () {
        cover.removeAttribute("src");
        cover.alt = game.title;
    });
    if (game.img_url) {
        cover.src = game.img_url;
    }

    // The text under it
    const body = document.createElement("div");
    body.className = "game-body";

    const title = document.createElement("h3");
    title.textContent = game.title;
    const info = document.createElement("small");
    info.textContent = game.genre + " · " + game.release_year;
    const price = document.createElement("p");
    price.className = "price";
    price.textContent = game.price;
    const description = document.createElement("p");
    description.className = "description";
    description.textContent = game.description;
    const platforms = document.createElement("small");
    platforms.textContent = game.platform;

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
    showGenreOptions();
    showGames();
}

start();
