package org.vamshi.controller;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.vamshi.service.JService;

@RestController
@RequestMapping("/api")
public class Jcontroller {
    private final JService jsonService;

    public Jcontroller(JService jsonService) {
        this.jsonService = jsonService;
    }


    @PostMapping(value = "/encode",produces = MediaType.TEXT_PLAIN_VALUE,consumes =MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> encode(
            @RequestBody String json,
            @RequestParam String nodeName) {

        return ResponseEntity.ok(jsonService.encodeNode(json, nodeName)
        );
    }
}
