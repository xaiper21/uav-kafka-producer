package ru.yandex.avia.uav;

import ru.yandex.avia.uav.dto.UavDto;
import ru.yandex.avia.uav.model.Coordinates;
import ru.yandex.avia.uav.model.Uav;

public class UavMapper {

    public static Uav toUav(UavDto uavDto) {
        if (uavDto == null) {
            return null;
        }

        Coordinates coordinates = null;
        if (uavDto.getCoordinates() != null) {
            coordinates = new Coordinates();
            coordinates.setLatitude(uavDto.getCoordinates().getLatitude());
            coordinates.setLongitude(uavDto.getCoordinates().getLongitude());
        }

        Uav uav = new Uav();
        uav.setUavModel(uavDto.getUavModel());
        uav.setCurrentSpeed(uavDto.getCurrentSpeed());
        uav.setCoordinates(coordinates);
        uav.setAltitude(uavDto.getAltitude());
        uav.setDetectorDevice(uavDto.getDetectorDevice());
        return uav;
    }
}