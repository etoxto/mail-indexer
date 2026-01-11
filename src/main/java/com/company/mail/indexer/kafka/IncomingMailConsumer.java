package com.company.mail.indexer.kafka;

import com.company.mail.indexer.dto.IncomingMailEvent;
import com.company.mail.indexer.service.IndexerService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class IncomingMailConsumer {

    private final IndexerService indexerService;

    public IncomingMailConsumer(IndexerService indexerService) {
        this.indexerService = indexerService;
    }

    @KafkaListener(
            topics = "incoming-mail",
            groupId = "${spring.kafka.consumer.group-id:mail-indexer}"
    )
    public void consume(IncomingMailEvent event) {
        indexerService.index(event);
    }
}
