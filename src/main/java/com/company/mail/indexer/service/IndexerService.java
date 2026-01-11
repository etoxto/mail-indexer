package com.company.mail.indexer.service;

import com.company.mail.indexer.dto.IncomingMailEvent;
import com.company.mail.indexer.search.MailDocument;
import com.company.mail.indexer.search.MailSearchRepository;
import org.springframework.stereotype.Service;

@Service
public class IndexerService {

    static final String BODY_PREVIEW_STUB = "Preview is not available yet";

    private final MailSearchRepository mailSearchRepository;

    public IndexerService(MailSearchRepository mailSearchRepository) {
        this.mailSearchRepository = mailSearchRepository;
    }

    public void index(IncomingMailEvent event) {
        MailDocument document = MailDocument.builder()
                .id(event.messageId())
                .userId(event.userId())
                .subject(event.subject())
                .from(event.from())
                .to(event.to())
                .dateReceived(event.dateReceived())
                .bodyPreview(BODY_PREVIEW_STUB)
                .build();
        mailSearchRepository.save(document);
    }
}
