package com.document.service.utils;

import com.document.service.entity.request.*;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataProcessorImpl implements DataProcessor {
    @Override
    public DocumentMetaData process(DocumentMetaData docRequest) {

        return DocumentMetaData.builder()
                .candidate(getCandidateDetails(docRequest))
                .orderDetails(getOrderDetails(docRequest))
                .build();
    }

    private OrderDetailsRequest getOrderDetails(DocumentMetaData docRequest){

        return OrderDetailsRequest.builder()
                .requestId(docRequest.getOrderDetails().getRequestId())
                .subRequestId(docRequest.getOrderDetails().getSubRequestId())
                .build();
    }

    private CandidateRequestDto getCandidateDetails(DocumentMetaData docRequest) {

        return CandidateRequestDto.builder()
                .firstName(docRequest.getCandidate().getFirstName())
                .middleName(docRequest.getCandidate().getMiddleName())
                .lastName(docRequest.getCandidate().getLastName())
                .email(docRequest.getCandidate().getEmail())
                .candidateIdentities(getCandidateIdentities(docRequest))
                .phoneNumbers(getCandidatePhoneNumber(docRequest))
                .build();
    }
    private List<CandidateIdentityDto> getCandidateIdentities(DocumentMetaData docRequest) {

        return docRequest.getCandidate().getCandidateIdentities().stream()
                .map(identity -> new CandidateIdentityDto(identity.getType(), identity.getValue()))
                .toList();
    }
    private List<PhoneNumberRequestDto> getCandidatePhoneNumber(DocumentMetaData docRequest) {

        return docRequest.getCandidate().getCandidateIdentities().stream()
                .map(identity -> new PhoneNumberRequestDto(identity.getType(), identity.getValue()))
                .toList();
    }
}
