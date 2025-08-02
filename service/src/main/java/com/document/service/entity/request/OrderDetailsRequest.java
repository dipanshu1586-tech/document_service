package com.document.service.entity.request;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDetailsRequest {

    @JacksonXmlProperty(localName = "RequestId")
    @NotBlank(message = "RequestId is required")
    private String requestId;

    @NotBlank(message = "RequestId is required")
    private String subRequestId;
}