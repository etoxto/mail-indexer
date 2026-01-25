package com.company.mail.indexer.config;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class ElasticsearchIndexConfig {

    private static final Logger LOGGER = LoggerFactory.getLogger(ElasticsearchIndexConfig.class);
    private static final String INDEX_NAME = "mails";

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final URI indexUri;

    public ElasticsearchIndexConfig(@Value("${ELASTIC_URIS:http://elasticsearch:9200}") String elasticUris) {
        String base = Arrays.stream(elasticUris.split(","))
                .map(String::trim)
                .filter(part -> !part.isEmpty())
                .findFirst()
                .orElse("http://elasticsearch:9200");
        if (base.endsWith("/")) {
            base = base.substring(0, base.length() - 1);
        }
        this.indexUri = URI.create(base + "/" + INDEX_NAME);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void createIndexIfNecessary() {
        try {
            HttpRequest head = HttpRequest.newBuilder(indexUri)
                    .method("HEAD", HttpRequest.BodyPublishers.noBody())
                    .build();
            HttpResponse<Void> headResponse = httpClient.send(head, HttpResponse.BodyHandlers.discarding());
            if (headResponse.statusCode() == 200) {
                LOGGER.debug("Elasticsearch index {} already exists", INDEX_NAME);
                return;
            }
            if (headResponse.statusCode() != 404) {
                throw new IllegalStateException("Unexpected status %d when checking index %s".formatted(
                        headResponse.statusCode(), INDEX_NAME));
            }
            String payload = """
                    {
                      "mappings": {
                        "properties": {
                          "subject": {"type": "text"},
                          "bodyPreview": {"type": "text"},
                          "from": {"type": "keyword"},
                          "to": {"type": "keyword"},
                          "userId": {"type": "keyword"},
                          "dateReceived": {"type": "date"}
                        }
                      }
                    }
                    """;
            HttpRequest create = HttpRequest.newBuilder(indexUri)
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(payload))
                    .build();
            HttpResponse<String> createResponse = httpClient.send(create, HttpResponse.BodyHandlers.ofString());
            if (createResponse.statusCode() >= 300) {
                throw new IllegalStateException("Failed to create Elasticsearch index %s. Status: %d, Response: %s"
                        .formatted(INDEX_NAME, createResponse.statusCode(), createResponse.body()));
            }
            LOGGER.info("Created Elasticsearch index {}", INDEX_NAME);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Failed to communicate with Elasticsearch", ex);
        } catch (IOException ex) {
            throw new IllegalStateException("Failed to communicate with Elasticsearch", ex);
        }
    }
}
