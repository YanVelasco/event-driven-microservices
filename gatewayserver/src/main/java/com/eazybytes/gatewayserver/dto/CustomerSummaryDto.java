package com.eazybytes.gatewayserver.dto;

import lombok.Builder;

@Builder
public record CustomerSummaryDto(
        CustomerDto customerDto,
        AccountsDto accountsDto,
        CardsDto cardsDto,
        LoansDto loansDto
) {
}
