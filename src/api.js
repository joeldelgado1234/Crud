let API = ""; 
// link del backend
// "http://localhost:8080/demoJPA"
// o
// "https://mi-backend.com/api"

export function setApiUrl(url) {
    API = url;
}

// =======================
// FUNCIONES CRUD
// =======================

export async function getPersons() {
    const res = await fetch(`${API}/persons`);
    return res.json();
}

export async function getPerson(id) {
    const res = await fetch(`${API}/persons/${id}`);
    return res.json();
}

export async function createPerson(person) {
    return await fetch(`${API}/persons`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(person)
    });
}

export async function updatePerson(id, person) {
    return await fetch(`${API}/${id}`, {
        method: "PATCH",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(person)
    });
}

export async function deletePerson(id) {
    return await fetch(`${API}/persons/${id}`, { method: "DELETE" });
}
