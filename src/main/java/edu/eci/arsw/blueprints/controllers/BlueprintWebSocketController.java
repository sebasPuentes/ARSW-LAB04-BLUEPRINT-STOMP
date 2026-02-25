package edu.eci.arsw.blueprints.controllers;

import edu.eci.arsw.blueprints.dto.BlueprintUpdate;
import edu.eci.arsw.blueprints.dto.DrawEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class BlueprintWebSocketController {

    private final SimpMessagingTemplate messagingTemplate;

    public BlueprintWebSocketController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/draw")
    public void onDraw(DrawEvent evt) {
        BlueprintUpdate update = new BlueprintUpdate(
                evt.author(),
                evt.name(),
                List.of(evt.point())
        );

        String topic = "/topic/blueprints." + evt.author() + "." + evt.name();
        messagingTemplate.convertAndSend(topic, update);
    }
}
