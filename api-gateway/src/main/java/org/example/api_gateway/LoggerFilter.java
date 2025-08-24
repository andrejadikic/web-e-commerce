package org.example.api_gateway;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.cloud.gateway.filter.*;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@Order(-2)
public class LoggerFilter implements GlobalFilter {

    private static final Logger log = LoggerFactory.getLogger(LoggerFilter.class);

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        log.info("[{}] {}", exchange.getRequest().getMethod(), exchange.getRequest().getPath());
        long startTime = System.currentTimeMillis();
        return chain.filter(exchange)
            .then(Mono.fromRunnable( () -> {
                long duration = System.currentTimeMillis() - startTime;
                log.info("Response: [{}] {} ({} ms) {} ",
                    exchange.getRequest().getMethod(),
                    exchange.getRequest().getPath(),
                    exchange.getResponse().getStatusCode(),
                    duration
                );
            }));
    }
}
