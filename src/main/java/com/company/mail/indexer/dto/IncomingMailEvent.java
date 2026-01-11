package com.company.mail.indexer.dto;

import java.time.Instant;

/**
 * Payload of a message consumed from the incoming-mail topic.
 */
public record IncomingMailEvent(
        String messageId,
        String userId,
        String subject,
        String from,
        String to,
        Instant dateReceived
) {
}
