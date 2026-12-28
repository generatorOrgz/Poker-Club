package ru.pokerclub.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

public class TableRequest {

    @Min(value = 1, message = "Номер стола должен быть больше 0")
    @Max(value = 10, message = "Максимальный номер стола — 10")
    private int number;

    @Min(value = 4, message = "Вместимость должна быть не менее 4 игроков")
    private int capacity;

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
