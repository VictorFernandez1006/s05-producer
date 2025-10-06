package com.coudevi.event;

import com.coudevi.dto.CursoResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

@Component
public class CursoEventProducer {
    private final KafkaTemplate<String, CursoResponse> kafkaTemplate;
    @Value("${app.kafka.topic}")
    private String topico;
    public CursoEventProducer(KafkaTemplate<String, CursoResponse> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void eventoCreacionCurso(CursoResponse cursoResponse){
        Message<CursoResponse> message = MessageBuilder
                .withPayload(cursoResponse)
                .setHeader(KafkaHeaders.KEY, cursoResponse.id().toString())
                .setHeader(KafkaHeaders.TOPIC, topico)
                .build();
        kafkaTemplate.send(message)
                .whenComplete((response, error) -> {
                    if (error == null){
                        System.out.println("Evento enviado a Kafka");
                    }else {
                        System.err.println("Evento no enviado a Kafka");
                    }
                });
    }
}
