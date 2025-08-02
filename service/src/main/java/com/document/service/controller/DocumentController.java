package com.document.service.controller;

import com.document.service.service.DocumentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.document.service.entity.request.DocumentMetaData;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/document")
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @PostMapping(value = "/save",consumes = {"application/xml"})
    public ResponseEntity<String> createDocument(@Valid @RequestBody DocumentMetaData doc) {
        documentService.saveAndNotifyWorkflow(doc);
        return ResponseEntity.ok("Document Saved");
    }
}
