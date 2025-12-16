package com.example.RiskScoringService.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/status-check")
@Slf4j
public class StatusCheckController {

    @GetMapping("/200")
    ResponseEntity<String> response200String() {
        log.info("Returning 200 OK from status check");
        return ResponseEntity.ok().body("200");
    }

    @GetMapping("/500")
    ResponseEntity<String> response500String() {
        log.info("Returning 500 Internal Server Error from status check");
        return ResponseEntity.internalServerError().build();
    }

}
