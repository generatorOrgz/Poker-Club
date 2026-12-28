package ru.pokerclub.web.dto;

import jakarta.validation.constraints.NotNull;
import ru.pokerclub.domain.enums.TableStatus;

public class TableStatusRequest {

    @NotNull(message = "Необходимо указать статус")
    private TableStatus status;

    public TableStatus getStatus() {
        return status;
    }

    public void setStatus(TableStatus status) {
        this.status = status;
    }
}
