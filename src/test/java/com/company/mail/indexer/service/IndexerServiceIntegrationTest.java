package com.company.mail.indexer.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import com.company.mail.indexer.TestIndexerApplication;
import com.company.mail.indexer.TestRepositoryConfiguration;
import com.company.mail.indexer.dto.IncomingMailEvent;
import com.company.mail.indexer.search.MailDocument;
import com.company.mail.indexer.search.MailSearchRepository;
import java.time.Instant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(classes = {TestIndexerApplication.class, TestRepositoryConfiguration.class})
class IndexerServiceIntegrationTest {

    @Autowired
    private IndexerService indexerService;

    @Autowired
    private MailSearchRepository mailSearchRepository;

    @BeforeEach
    void resetRepository() {
        Mockito.reset(mailSearchRepository);
    }

    @Test
    void indexPersistsDocumentWithBodyPreviewStub() {
        IncomingMailEvent event = new IncomingMailEvent(
                "msg-1",
                "user-1",
                "Important topic",
                "alice@example.com",
                "bob@example.com",
                Instant.parse("2024-06-01T10:15:30Z")
        );

        indexerService.index(event);

        ArgumentCaptor<MailDocument> captor = ArgumentCaptor.forClass(MailDocument.class);
        verify(mailSearchRepository).save(captor.capture());

        MailDocument document = captor.getValue();
        assertThat(document.getId()).isEqualTo(event.messageId());
        assertThat(document.getUserId()).isEqualTo(event.userId());
        assertThat(document.getSubject()).isEqualTo(event.subject());
        assertThat(document.getFrom()).isEqualTo(event.from());
        assertThat(document.getTo()).isEqualTo(event.to());
        assertThat(document.getDateReceived()).isEqualTo(event.dateReceived());
        assertThat(document.getBodyPreview()).isEqualTo(IndexerService.BODY_PREVIEW_STUB);
    }

    @Test
    void indexHandlesMissingOptionalFields() {
        IncomingMailEvent event = new IncomingMailEvent(
                "msg-2",
                "user-2",
                null,
                null,
                "team@example.com",
                Instant.now()
        );

        indexerService.index(event);

        ArgumentCaptor<MailDocument> captor = ArgumentCaptor.forClass(MailDocument.class);
        verify(mailSearchRepository, times(1)).save(captor.capture());
        assertThat(captor.getValue().getSubject()).isNull();
        assertThat(captor.getValue().getFrom()).isNull();
    }

}
