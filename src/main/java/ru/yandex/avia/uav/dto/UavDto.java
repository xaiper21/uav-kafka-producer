package ru.yandex.avia.uav.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class UavDto {
    @NotBlank(message = "Название модели не должно быть пустым")
    private String uavModel;
    @Positive(message = "Скорость не может быть отрицательной")
    private double currentSpeed;
    private CoordinatesDto coordinates;
    @Positive(message = "Высота не может быть отрицательной")
    private double altitude;
    @NotBlank(message = "Название устройства обнаружения не может быть пустым")
    private String detectorDevice;
}
