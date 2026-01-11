package com.company.mail.indexer;

import com.company.mail.indexer.search.MailSearchRepository;
import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class TestRepositoryConfiguration {

    @Bean
    public MailSearchRepository mailSearchRepository() {
        return Mockito.mock(MailSearchRepository.class);
    }
}
