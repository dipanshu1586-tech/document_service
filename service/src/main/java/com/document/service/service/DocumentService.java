package com.document.service.service;

import com.document.service.entity.request.DocumentMetaData;
//import com.document.service.repository.DocumentRepository;
import com.document.service.utils.DataProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DataProcessor dataProcessor;
    private final WebClient workflowWebClient;

    public void saveAndNotifyWorkflow(DocumentMetaData docRequest) {

        DocumentMetaData metaData = dataProcessor.process(docRequest);

        workflowWebClient.post()
                .uri("/documents")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(metaData)
                .retrieve()
                .bodyToMono(Void.class)
                .subscribe();
    }
}
