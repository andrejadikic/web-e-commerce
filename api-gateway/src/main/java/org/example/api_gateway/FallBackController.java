package org.example.api_gateway;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("fallback")
public class FallBackController {

    @GetMapping("/{serviceName}")
    public ResponseEntity<String> userFallback(
        @PathVariable String serviceName
    ) {
        return ResponseEntity.ok(getMessage(serviceName));
    }

    private String getMessage(final String serviceName){
        if (serviceName == null || serviceName.isBlank()) {
            return  "Service is unavailable. Try later.";
        }
        return serviceName.substring(0, 1).toUpperCase() +
            serviceName.substring(1) +
            " is unavailable. Try later.";
    }
}
