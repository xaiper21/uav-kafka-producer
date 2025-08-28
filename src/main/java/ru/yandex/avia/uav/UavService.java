package ru.yandex.avia.uav;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import ru.yandex.avia.uav.dto.UavDto;

@Service
@AllArgsConstructor
public class UavService {
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;
    private static final String TOPIC_NAME = "uav-detection-topic";

    public void sendUavDetection(UavDto uavDto) throws JsonProcessingException {
        String message = objectMapper.writeValueAsString(UavMapper.toUav(uavDto));
        kafkaTemplate.send(TOPIC_NAME, message);
    }
}