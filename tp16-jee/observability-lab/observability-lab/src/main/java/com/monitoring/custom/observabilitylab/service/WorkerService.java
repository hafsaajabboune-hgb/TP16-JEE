package com.monitoring.custom.observabilitylab.service;

// Import des librairies
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Timer;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class WorkerService {

    private final MeterRegistry meterRegistry;  // Pour enregistrer les metriques Prometheus

    // Metriques personnalisees
    private Counter requestCounter;
    private Timer processingTimer;
    private Counter failureCounter;

    private final Random randomGenerator = new Random();
    private int internalCounter = 0;

    /**
     * Cette methode s'execute apres la construction du bean
     * Initialise les metriques Prometheus
     */
    @PostConstruct
    public void setupMetrics() {
        log.info("Initialisation des metriques personnalisees");

        // Compteur de requetes
        this.requestCounter = Counter.builder("app.requests.total")
                .description("Nombre total de requetes recues")
                .tag("service", "worker")
                .register(meterRegistry);

        // Timer pour mesurer le temps d'execution
        this.processingTimer = Timer.builder("app.processing.duration")
                .description("Temps d'execution des traitements")
                .publishPercentiles(0.5, 0.9, 0.99)
                .register(meterRegistry);

        // Compteur d'echecs
        this.failureCounter = Counter.builder("app.errors.total")
                .description("Nombre d'erreurs rencontrees")
                .register(meterRegistry);
    }

    /**
     * Methode principale qui simule un travail
     */
    public String doHeavyWork() {
        internalCounter++;
        requestCounter.increment();

        log.trace("Debut du traitement #{}", internalCounter);

        long startNano = System.nanoTime();

        try {
            // Simulation de charge aleatoire entre 200ms et 800ms
            int sleepTime = 200 + randomGenerator.nextInt(600);
            log.debug("Simulation d'un travail pendant {} ms", sleepTime);

            // Simulation d'une erreur aleatoire (10% de chance)
            if (randomGenerator.nextInt(10) == 0) {
                log.warn("Erreur simulee dans le traitement");
                failureCounter.increment();
                return "ERREUR: Probleme technique simule";
            }

            Thread.sleep(sleepTime);

            log.info("Travail #{} termine avec succes", internalCounter);
            return "SUCCES: Travail effectue en " + sleepTime + "ms";

        } catch (InterruptedException e) {
            log.error("Le traitement a ete interrompu", e);
            Thread.currentThread().interrupt();
            failureCounter.increment();
            return "ERREUR: Traitement interrompu";

        } finally {
            long durationNano = System.nanoTime() - startNano;
            processingTimer.record(durationNano, TimeUnit.NANOSECONDS);
        }
    }

    /**
     * Methode avec delai personnalisable
     */
    public String executeWithCustomDelay(int delayMs) {
        requestCounter.increment();
        log.debug("Execution avec delai personnalise: {} ms", delayMs);

        try {
            Thread.sleep(delayMs);
            return "Traitement avec delai de " + delayMs + "ms - OK";
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return "Traitement echoue";
        }
    }
}