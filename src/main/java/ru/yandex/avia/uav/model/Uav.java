package ru.yandex.avia.uav.model;

import lombok.Data;

@Data
public class Uav {
    private String uavModel;
    private double currentSpeed;
    private Coordinates coordinates;
    private double altitude;
    private String detectorDevice;
}
