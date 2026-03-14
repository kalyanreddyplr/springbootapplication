package com.sap.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sap.dto.PramaryPackDTO;
import com.sap.service.PrimarypackingrService;

@RestController
@RequestMapping("/api/kafka")
public class PrimarypackingController {

    @Autowired
    private PrimarypackingrService kafkaProducerService;

    @PostMapping("/primary")
    public String sendMessage(@RequestBody PramaryPackDTO mainRequestDTO) {
        kafkaProducerService.sendMessage(mainRequestDTO);  // Send message to Kafka topic
        return "Message sent successfully!";
    }}
