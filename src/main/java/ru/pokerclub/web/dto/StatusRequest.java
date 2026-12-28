package ru.pokerclub.web.dto;

import jakarta.validation.constraints.NotNull;
import ru.pokerclub.domain.enums.TournamentStatus;

public class StatusRequest {

    @NotNull(message = "Необходимо указать статус")
    private TournamentStatus status;

    public TournamentStatus getStatus() {
        return status;
    }

    public void setStatus(TournamentStatus status) {
        this.status = status;
    }
}
