const API = "/api";

async function request(url, options = {}) {
    const response = await fetch(API + url, {
        headers: {
            "Content-Type": "application/json",
            ...options.headers
        },
        ...options
    });

    if (response.status === 204) {
        return null;
    }

    const data = await response.json();

    if (!response.ok) {
        throw new Error(data.error || "Произошла ошибка");
    }

    return data;
}

function notify(message) {
    const notification = document.getElementById("notification");
    notification.textContent = message;
    notification.classList.add("show");

    setTimeout(() => {
        notification.classList.remove("show");
    }, 3000);
}

function showError(error) {
    notify(error.message);
}

function createItem(container, text, buttons = []) {
    const item = document.createElement("div");
    item.className = "item";

    const paragraph = document.createElement("p");
    paragraph.textContent = text;
    item.appendChild(paragraph);

    buttons.forEach(({ label, action, id }) => {
        const button = document.createElement("button");
        button.textContent = label;
        button.dataset.action = action;
        button.dataset.id = id;
        item.appendChild(button);
    });

    container.appendChild(item);
}

document.querySelectorAll(".nav-button").forEach(button => {
    button.addEventListener("click", () => {
        document.querySelectorAll(".nav-button").forEach(item =>
            item.classList.remove("active")
        );

        document.querySelectorAll(".section").forEach(section =>
            section.classList.remove("active")
        );

        button.classList.add("active");
        document.getElementById(button.dataset.section).classList.add("active");
    });
});

async function loadPlayers() {
    const players = await request("/players");
    const container = document.getElementById("players-list");
    container.replaceChildren();

    players.forEach(player => {
        createItem(
            container,
            `ID: ${player.id} | Имя: ${player.name} | Возраст: ${player.age}`,
            [{ label: "Удалить", action: "delete-player", id: player.id }]
        );
    });
}

document.getElementById("player-form").addEventListener("submit", async event => {
    event.preventDefault();

    try {
        await request("/players", {
            method: "POST",
            body: JSON.stringify({
                name: document.getElementById("player-name").value,
                age: Number(document.getElementById("player-age").value)
            })
        });

        event.target.reset();
        await loadPlayers();
        notify("Игрок добавлен");
    } catch (error) {
        showError(error);
    }
});

async function loadTournaments() {
    const tournaments = await request("/tournaments");
    const container = document.getElementById("tournaments-list");
    container.replaceChildren();

    tournaments.forEach(tournament => {
        createItem(
            container,
            `ID: ${tournament.id} | ${tournament.name} | Начало: ${tournament.startTime} | Мест: ${tournament.capacity} | Статус: ${tournament.status}`,
            [
                {
                    label: "Активировать",
                    action: "activate-tournament",
                    id: tournament.id
                },
                {
                    label: "Завершить",
                    action: "complete-tournament",
                    id: tournament.id
                }
            ]
        );
    });
}

document.getElementById("tournament-form").addEventListener("submit", async event => {
    event.preventDefault();

    try {
        await request("/tournaments", {
            method: "POST",
            body: JSON.stringify({
                name: document.getElementById("tournament-name").value,
                startTime: document.getElementById("tournament-time").value,
                capacity: Number(document.getElementById("tournament-capacity").value)
            })
        });

        event.target.reset();
        await loadTournaments();
        notify("Турнир создан");
    } catch (error) {
        showError(error);
    }
});

async function loadTables() {
    const tables = await request("/tables");
    const container = document.getElementById("tables-list");
    container.replaceChildren();

    tables.forEach(table => {
        createItem(
            container,
            `ID: ${table.id} | Стол №${table.number} | Вместимость: ${table.capacity} | Статус: ${table.status}`,
            [{
                label: table.status === "AVAILABLE" ? "Занять" : "Освободить",
                action: "toggle-table",
                id: table.id
            }]
        );
    });
}

document.getElementById("table-form").addEventListener("submit", async event => {
    event.preventDefault();

    try {
        await request("/tables", {
            method: "POST",
            body: JSON.stringify({
                number: Number(document.getElementById("table-number").value),
                capacity: Number(document.getElementById("table-capacity").value)
            })
        });

        event.target.reset();
        await loadTables();
        notify("Стол добавлен");
    } catch (error) {
        showError(error);
    }
});

async function loadRegistrations(tournamentId) {
    const registrations = await request(
        `/registrations/tournament/${tournamentId}`
    );

    const container = document.getElementById("registrations-list");
    container.replaceChildren();

    registrations.forEach(registration => {
        createItem(
            container,
            `Регистрация №${registration.id} | Игрок: ${registration.playerId} | Турнир: ${registration.tournamentId} | Дата: ${registration.registeredAt}`,
            [{
                label: "Отменить",
                action: "cancel-registration",
                id: registration.id
            }]
        );
    });
}

document.getElementById("registration-form").addEventListener("submit", async event => {
    event.preventDefault();

    try {
        const tournamentId = Number(
            document.getElementById("registration-tournament").value
        );

        await request("/registrations", {
            method: "POST",
            body: JSON.stringify({
                playerId: Number(
                    document.getElementById("registration-player").value
                ),
                tournamentId
            })
        });

        await loadRegistrations(tournamentId);
        notify("Игрок зарегистрирован на турнир");
    } catch (error) {
        showError(error);
    }
});

document.addEventListener("click", async event => {
    const button = event.target.closest("button[data-action]");
    if (!button) return;

    const id = button.dataset.id;
    const action = button.dataset.action;

    try {
        if (action === "delete-player") {
            await request(`/players/${id}`, { method: "DELETE" });
            await loadPlayers();
            notify("Игрок удалён");
        }

        if (action === "activate-tournament") {
            await request(`/tournaments/${id}/status`, {
                method: "PATCH",
                body: JSON.stringify({ status: "ACTIVE" })
            });
            await loadTournaments();
            notify("Турнир активирован");
        }

        if (action === "complete-tournament") {
            await request(`/tournaments/${id}/status`, {
                method: "PATCH",
                body: JSON.stringify({ status: "COMPLETED" })
            });
            await loadTournaments();
            notify("Турнир завершён");
        }

        if (action === "toggle-table") {
            const tables = await request("/tables");
            const table = tables.find(item => item.id === Number(id));

            const newStatus = table.status === "AVAILABLE"
                ? "OCCUPIED"
                : "AVAILABLE";

            await request(`/tables/${id}/status`, {
                method: "PATCH",
                body: JSON.stringify({ status: newStatus })
            });

            await loadTables();
            notify("Статус стола изменён");
        }

        if (action === "cancel-registration") {
            await request(`/registrations/${id}`, { method: "DELETE" });

            const tournamentId = Number(
                document.getElementById("registration-tournament").value
            );

            await loadRegistrations(tournamentId);
            notify("Регистрация отменена");
        }
    } catch (error) {
        showError(error);
    }
});

async function initialize() {
    try {
        await Promise.all([
            loadPlayers(),
            loadTournaments(),
            loadTables()
        ]);
    } catch (error) {
        showError(error);
    }
}

initialize();
