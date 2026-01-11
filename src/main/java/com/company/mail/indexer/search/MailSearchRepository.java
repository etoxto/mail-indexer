package com.company.mail.indexer.search;

import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface MailSearchRepository extends ElasticsearchRepository<MailDocument, String> {
}
