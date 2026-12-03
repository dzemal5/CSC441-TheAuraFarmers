// Builds the home page. The games come from Supabase (see supabase.js).

// ---------- Trending game ----------

// 414000 becomes "414K"
function formatViewers(number) {
    return Math.round(number / 1000) + "K";
}

function showTrending(games) {
    // Only games with a viewers number, most watched first
    const trending = games.filter(function (game) {
        return game.viewers;
    });
    trending.sort(function (a, b) {
        return b.viewers - a.viewers;
    });

    // Hide the box if no game has a viewers number yet
    if (trending.length < 4) {
        document.querySelector("#trending").hidden = true;
        return;
    }

    const top = trending[0];
    const search = encodeURIComponent(top.title);

    document.querySelector("#trending-title").textContent = top.title;
    document.querySelector("#trending-info").textContent =
        formatViewers(top.viewers) + " watching · " + top.year + " · " + top.genre + " · " + (top.platforms || []).join(", ");
    document.querySelector("#trending-description").textContent = top.description;
    document.querySelector("#trending-watch").href = "https://www.twitch.tv/search?term=" + search;
    document.querySelector("#trending-trailer").href = "https://www.youtube.com/results?search_query=" + search + "+official+trailer";
    document.querySelector("#trending").style.borderLeftColor = top.color || "#444";

    // The next three go in the "Also trending" list
    const alsoList = document.querySelector("#also-trending");
    for (let i = 1; i <= 3; i++) {
        const item = document.createElement("li");
        item.textContent = (i + 1) + ". " + trending[i].title + " (" + formatViewers(trending[i].viewers) + " watching)";
        alsoList.appendChild(item);
    }
}

async function start() {
    try {
        showTrending(await getGames());
    } catch (error) {
        document.querySelector("#trending").hidden = true;
        console.error(error);
    }
}

start();
