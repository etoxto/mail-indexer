package com.company.mail.indexer.search;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch._types.ElasticsearchException;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class MailSearchRepository {

    private static final Logger LOGGER = LoggerFactory.getLogger(MailSearchRepository.class);
    private static final String INDEX_NAME = "mails";

    private final ElasticsearchClient client;

    public MailSearchRepository(ElasticsearchClient client) {
        this.client = client;
    }

    public void save(MailDocument document) {
        try {
            client.index(request -> request
                    .index(INDEX_NAME)
                    .id(document.getId())
                    .document(document)
            );
        } catch (IOException | ElasticsearchException e) {
            throw new IllegalStateException("Failed to index message %s".formatted(document.getId()), e);
        }
    }

}
