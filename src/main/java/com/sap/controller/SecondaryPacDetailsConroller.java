package com.sap.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sap.dto.CasePackingRequestDTO;
import com.sap.dto.SecondaryPackingDTO;
import com.sap.service.SecondarypackingrService;

@RestController
@RequestMapping("/api/kafka")
public class SecondaryPacDetailsConroller {

	

	    @Autowired
	    private SecondarypackingrService kafkaProducerService;

	    @PostMapping("/secondaryDetails")
	    public String sendMessage(@RequestBody CasePackingRequestDTO mainRequestDTO) {
	        kafkaProducerService.sendMessagedetails(mainRequestDTO);  // Send message to Kafka topic
	        return "Message sent successfully!";
	    }
	}
