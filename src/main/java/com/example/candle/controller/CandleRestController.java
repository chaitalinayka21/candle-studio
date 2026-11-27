package com.example.candle.controller;

import com.example.candle.model.Candle;
import com.example.candle.repository.CandleRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Objects;

@RestController
@RequestMapping("/api/candles")
public class CandleRestController {

    private static final Logger log = LoggerFactory.getLogger(CandleRestController.class);
    private final CandleRepository repository;

    public CandleRestController(CandleRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public ResponseEntity<Candle> create(@RequestBody Candle candle) {
        log.info("API POST /api/candles - creating '{}'", candle.getTitle());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(repository.save(Objects.requireNonNull(candle, "Candle must not be null")));
    }

    @GetMapping
    public List<Candle> getAll() {
        log.info("API GET /api/candles - fetching all");
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Candle getById(@PathVariable Long id) {
        log.info("API GET /api/candles/{}", id);
        return repository.findById(Objects.requireNonNull(id, "ID must not be null"))
                .orElseThrow(() -> new RuntimeException("Candle not found with ID: " + id));
    }

    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable Long id) {
        log.info("API DELETE /api/candles/{}", id);
        Candle candle = repository.findById(Objects.requireNonNull(id, "ID must not be null"))
                .orElseThrow(() -> new RuntimeException("Candle not found with ID: " + id));
        repository.delete(Objects.requireNonNull(candle, "Candle must not be null"));
        return Map.of("message", "Deleted candle ID " + id);
    }

    @GetMapping("/test-error")
    public void testSentryError() {
        throw new RuntimeException("Test error triggered for Sentry & Logger verification!");
    }
}