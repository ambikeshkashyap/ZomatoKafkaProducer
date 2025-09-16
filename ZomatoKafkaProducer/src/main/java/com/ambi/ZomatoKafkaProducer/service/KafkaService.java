package com.ambi.ZomatoKafkaProducer.service;

import com.ambi.ZomatoKafkaProducer.config.AppConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import javax.swing.*;

@Service
public class KafkaService {

    @Autowired
    private KafkaTemplate<String , String> kafkaTemplate;

    private Logger logger = LoggerFactory.getLogger(KafkaService.class);

    public boolean updateLocation(String location){

        this.kafkaTemplate.send(AppConstants.LOCATION_TOPIC, location);
        this.logger.info("message produced");
        return true;
    }

}
