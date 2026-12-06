package com.eazybytes.gatewayserver.handler;

import com.eazybytes.gatewayserver.dto.*;
import com.eazybytes.gatewayserver.service.client.CustomerSummaryClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Component
@RequiredArgsConstructor
public class CustomerCompositeHandler {

    private final CustomerSummaryClient customerSummaryClient;

    public Mono<ServerResponse> fetchCustomerSummary(ServerRequest serverRequest) {

        String mobileNumber = serverRequest.queryParam("mobileNumber").get();

        Mono<ResponseEntity<CustomerDto>> customerDetails = customerSummaryClient.fetchCustomerDetails(mobileNumber);
        Mono<ResponseEntity<AccountsDto>> accountsDetails = customerSummaryClient.fetchAccountsDetails(mobileNumber);
        Mono<ResponseEntity<CardsDto>> cardsDetails = customerSummaryClient.fetchCardsDetails(mobileNumber);
        Mono<ResponseEntity<LoansDto>> loansDetails = customerSummaryClient.fetchLoansDetails(mobileNumber);


        return Mono.zip(customerDetails, accountsDetails, loansDetails, cardsDetails)
                .flatMap(tuple -> {
                    CustomerDto customerDto = tuple.getT1().getBody();
                    AccountsDto accountsDto = tuple.getT2().getBody();
                    CardsDto cardsDto = tuple.getT4().getBody();
                    LoansDto loansDto = tuple.getT3().getBody();

                    CustomerSummaryDto customerSummaryDto = CustomerSummaryDto.builder()
                            .customerDto(customerDto)
                            .accountsDto(accountsDto)
                            .cardsDto(cardsDto)
                            .loansDto(loansDto)
                            .build();

                    return ServerResponse.ok().contentType(APPLICATION_JSON).body(BodyInserters.fromValue(customerSummaryDto));
                })
                .onErrorResume(e -> ServerResponse.badRequest().bodyValue("Error occurred: " + e.getMessage()));

    }

}
