// Talks to the team Supabase project. Only the public "publishable" key goes here
// (it can only read, because of the RLS policy). Never put the service-role key in this file.
const SUPABASE_URL = "https://flwknqprdmkwcqlvfgxe.supabase.co";
const SUPABASE_KEY = "sb_publishable_rCWvnTdr8aKITsWo04tEiw_4Hu8DOJb";

// These match the "platform" column in Supabase
const PLATFORMS = ["Xbox", "PlayStation", "Nintendo Switch", "PC"];

// GET the list of games
async function getGames() {
    const response = await fetch(SUPABASE_URL + "/rest/v1/showcase_items?select=*&order=title", {
        headers: { apikey: SUPABASE_KEY, Authorization: "Bearer " + SUPABASE_KEY }
    });
    if (!response.ok) {
        throw new Error("Supabase returned " + response.status);
    }
    return response.json();
}

// GET one game by its id (a new request, separate from the list)
async function getGame(id) {
    const response = await fetch(SUPABASE_URL + "/rest/v1/showcase_items?select=*&id=eq." + encodeURIComponent(id), {
        headers: { apikey: SUPABASE_KEY, Authorization: "Bearer " + SUPABASE_KEY }
    });
    if (!response.ok) {
        throw new Error("Supabase returned " + response.status);
    }
    const rows = await response.json();
    return rows[0] || null;
}
