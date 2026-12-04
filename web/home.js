// Builds the home page. The games come from Supabase (see supabase.js).

// A small card that links to the game's Details page
function makeTile(game) {
    const tile = document.createElement("a");
    tile.className = "game";
    tile.href = "details.html?id=" + encodeURIComponent(game.id);

    const cover = document.createElement("img");
    cover.className = "cover";
    cover.alt = game.title;
    if (game.img_url) {
        cover.src = game.img_url;
    }
    // A broken link leaves a plain box with the title
    cover.addEventListener("error", function () {
        cover.removeAttribute("src");
    });

    const body = document.createElement("div");
    body.className = "game-body";
    const title = document.createElement("h3");
    title.textContent = game.title;
    const info = document.createElement("small");
    info.textContent = game.genre + " · " + game.release_year;
    body.append(title, info);

    tile.append(cover, body);
    return tile;
}

// A heading with a row of tiles under it
function addShelf(name, games) {
    if (games.length === 0) {
        return;
    }
    const heading = document.createElement("h2");
    heading.textContent = name;
    const row = document.createElement("div");
    row.className = "game-list swipe";
    for (const game of games) {
        row.appendChild(makeTile(game));
    }
    document.querySelector("#shelves").append(heading, row);
}

function showShelves(games) {
    const thisYear = new Date().getFullYear();
    addShelf("Coming soon", games.filter(function (game) {
        return Number(game.release_year) > thisYear;
    }));
    for (const platform of PLATFORMS) {
        addShelf(platform, games.filter(function (game) {
            return game.platform === platform;
        }));
    }
}

function showLatest(games) {
    if (games.length === 0) {
        document.querySelector("#latest").hidden = true;
        return;
    }

    // Newest release year first
    games.sort(function (a, b) {
        return Number(b.release_year) - Number(a.release_year);
    });

    const top = games[0];
    document.querySelector("#latest-title").textContent = top.title;
    if (top.img_url) {
        const image = document.querySelector("#latest-image");
        // Hide the picture if the link is broken
        image.addEventListener("error", function () {
            image.hidden = true;
        });
        image.src = top.img_url;
        image.alt = top.title + " cover";
        image.hidden = false;
    }
    document.querySelector("#latest-info").textContent =
        top.release_year + " · " + top.genre + " · " + top.platform;
    document.querySelector("#latest-description").textContent = top.description;
    document.querySelector("#latest-link").href = "details.html?id=" + encodeURIComponent(top.id);

    // The next three go in the "Also new" list
    const alsoList = document.querySelector("#also-latest");
    for (const game of games.slice(1, 4)) {
        const link = document.createElement("a");
        link.href = "details.html?id=" + encodeURIComponent(game.id);
        link.textContent = game.title + " (" + game.release_year + ")";
        const item = document.createElement("li");
        item.appendChild(link);
        alsoList.appendChild(item);
    }
}

async function start() {
    try {
        const games = await getGames();
        // "Latest release" should not include games that are not out yet
        const released = games.filter(function (game) {
            return Number(game.release_year) <= new Date().getFullYear();
        });
        showLatest(released);
        showShelves(games);
    } catch (error) {
        document.querySelector("#latest").hidden = true;
        document.querySelector("#shelves").textContent = "Could not load games: " + error.message;
        console.error(error);
    }
}

start();
