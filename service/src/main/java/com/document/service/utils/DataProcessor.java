package com.document.service.utils;

import com.document.service.entity.request.DocumentMetaData;

public interface DataProcessor {
    DocumentMetaData process(DocumentMetaData docRequest);
}
