package com.company.mail.indexer.search;

import java.time.Instant;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

@Document(indexName = "mails")
public class MailDocument {

    @Id
    private String id;
    private String userId;
    private String subject;
    private String from;
    private String to;
    private Instant dateReceived;
    private String bodyPreview;

    public MailDocument() {
    }

    public MailDocument(
            String id,
            String userId,
            String subject,
            String from,
            String to,
            Instant dateReceived,
            String bodyPreview
    ) {
        this.id = id;
        this.userId = userId;
        this.subject = subject;
        this.from = from;
        this.to = to;
        this.dateReceived = dateReceived;
        this.bodyPreview = bodyPreview;
    }

    public static MailDocumentBuilder builder() {
        return new MailDocumentBuilder();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public Instant getDateReceived() {
        return dateReceived;
    }

    public void setDateReceived(Instant dateReceived) {
        this.dateReceived = dateReceived;
    }

    public String getBodyPreview() {
        return bodyPreview;
    }

    public void setBodyPreview(String bodyPreview) {
        this.bodyPreview = bodyPreview;
    }

    public static final class MailDocumentBuilder {
        private String id;
        private String userId;
        private String subject;
        private String from;
        private String to;
        private Instant dateReceived;
        private String bodyPreview;

        private MailDocumentBuilder() {
        }

        public MailDocumentBuilder id(String id) {
            this.id = id;
            return this;
        }

        public MailDocumentBuilder userId(String userId) {
            this.userId = userId;
            return this;
        }

        public MailDocumentBuilder subject(String subject) {
            this.subject = subject;
            return this;
        }

        public MailDocumentBuilder from(String from) {
            this.from = from;
            return this;
        }

        public MailDocumentBuilder to(String to) {
            this.to = to;
            return this;
        }

        public MailDocumentBuilder dateReceived(Instant dateReceived) {
            this.dateReceived = dateReceived;
            return this;
        }

        public MailDocumentBuilder bodyPreview(String bodyPreview) {
            this.bodyPreview = bodyPreview;
            return this;
        }

        public MailDocument build() {
            return new MailDocument(id, userId, subject, from, to, dateReceived, bodyPreview);
        }
    }
}
