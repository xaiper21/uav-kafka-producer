package ru.yandex.avia.uav;

import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.yandex.avia.uav.dto.UavDto;

@RestController
@RequestMapping("/uav")
@AllArgsConstructor
public class UavController {
    private final UavService uavService;

    @PostMapping("/detection")
    public ResponseEntity<String> registerUav(@Valid @RequestBody UavDto uavDto) {
        try {
            uavService.sendUavDetection(uavDto);
            return ResponseEntity.ok("Данные успешно отправлены в Kafka.");
        } catch (JsonProcessingException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ошибка при обработке JSON: " + e.getMessage());
        }
    }
}