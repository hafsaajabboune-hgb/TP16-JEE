package com.monitoring.custom.observabilitylab.controller;

// Import des librairies
import com.monitoring.custom.observabilitylab.service.WorkerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j                          // Pour utiliser log.info(), log.debug()
@RestController                 // Pour exposer des endpoints REST
@RequestMapping("/api/v1")      // Base URL: http://localhost:8080/api/v1
@RequiredArgsConstructor        // Lombok genere le constructeur automatiquement
public class ProcessController {

    private final WorkerService workerService;  // Injection du service

    /**
     * Endpoint principal - lance un traitement
     * GET /api/v1/start
     */
    @GetMapping("/start")
    public String startProcessing() {
        log.debug("Appel de l'endpoint /start");
        long startTime = System.currentTimeMillis();

        String result = workerService.doHeavyWork();

        long duration = System.currentTimeMillis() - startTime;
        log.info("Traitement termine en {} ms", duration);

        return result + " | duree: " + duration + "ms";
    }

    /**
     * Endpoint avec parametre personnalisable
     * GET /api/v1/process?wait=500
     */
    @GetMapping("/process")
    public String processWithDelay(@RequestParam(defaultValue = "300") int wait) {
        log.debug("Appel avec delai: {} ms", wait);
        return workerService.executeWithCustomDelay(wait);
    }

    /**
     * Endpoint pour verifier l'etat de l'application
     * GET /api/v1/check
     */
    @GetMapping("/check")
    public String healthCheck() {
        return "{\"status\":\"running\",\"timestamp\":" + System.currentTimeMillis() + "}";
    }
}