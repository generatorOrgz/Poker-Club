package ru.pokerclub.web.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class PlayerRequest {

    @NotBlank(message = "Имя не должно быть пустым")
    @Pattern(
            regexp = "^[\\p{L} -]+$",
            message = "Имя не должно содержать цифры или спецсимволы"
    )
    private String name;

    @Min(value = 18, message = "Возраст должен быть не меньше 18 лет")
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
