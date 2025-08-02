package com.document.service.entity.request;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JacksonXmlRootElement(localName = "DocumentMetaData")
public class DocumentMetaData {

    private OrderDetailsRequest orderDetails;
    private CandidateRequestDto candidate;
    private List<DocumentsDto> documents;
}