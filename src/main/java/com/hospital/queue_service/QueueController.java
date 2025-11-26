package com.hospital.queue_service;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/queue")
public class QueueController {

    @PostMapping("/generate")
    public QueueResponse generate(@RequestBody QueueRequest request) {
        QueueResponse response = new QueueResponse();

        response.setIdAntrian("ANTR-01");
        response.setNomorAntrian(23);
        response.setLoket("Umum");
        response.setStatus("MENUNGGU");

        return response;
    }
}
