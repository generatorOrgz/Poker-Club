package ru.pokerclub.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class TournamentRequest {

    @NotBlank(message = "Название турнира не должно быть пустым")
    private String name;

    @NotNull(message = "Необходимо указать дату и время")
    private LocalDateTime startTime;

    @Min(value = 5, message = "Количество мест должно быть не менее 5")
    private int capacity;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
