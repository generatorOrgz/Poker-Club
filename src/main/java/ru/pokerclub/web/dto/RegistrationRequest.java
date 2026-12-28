package ru.pokerclub.web.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class RegistrationRequest {

    @NotNull(message = "Необходимо указать ID игрока")
    @Positive(message = "ID игрока должен быть положительным")
    private Long playerId;

    @NotNull(message = "Необходимо указать ID турнира")
    @Positive(message = "ID турнира должен быть положительным")
    private Long tournamentId;

    public Long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }

    public Long getTournamentId() {
        return tournamentId;
    }

    public void setTournamentId(Long tournamentId) {
        this.tournamentId = tournamentId;
    }
}
