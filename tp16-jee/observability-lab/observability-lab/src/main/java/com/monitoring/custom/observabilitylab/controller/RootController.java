package com.monitoring.custom.observabilitylab.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.view.RedirectView;

@Controller // Attention : on utilise @Controller et pas @RestController ici
public class RootController {

    @GetMapping("/")
    public RedirectView redirectToApi() {
        // Redirige automatiquement vers l'endpoint de vérification d'état
        return new RedirectView("/api/v1/check");

        // (Note : tu peux remplacer "/api/v1/check" par "/api/v1/start"
        // si tu préfères que la page d'accueil lance directement le traitement)
    }
}