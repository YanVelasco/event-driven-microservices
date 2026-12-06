package com.eazybytes.gatewayserver.router;

import com.eazybytes.gatewayserver.handler.CustomerCompositeHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@Configuration(proxyBeanMethods = false)
public class CustomerCompositeRouter {

    @Bean
    public RouterFunction<ServerResponse> customerCompositeRoute(CustomerCompositeHandler customerCompositeHandler) {
        return RouterFunctions.route(RequestPredicates
                        .GET("api/composite/fetchCustomerSummary")
                        .and(RequestPredicates.accept(APPLICATION_JSON))
                        .and(RequestPredicates.queryParam("mobileNumber", param -> true))
                , customerCompositeHandler::fetchCustomerSummary);
    }

}
