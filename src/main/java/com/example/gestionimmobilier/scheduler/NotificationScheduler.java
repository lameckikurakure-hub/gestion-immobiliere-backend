package com.example.gestionimmobilier.scheduler;

import com.example.gestionimmobilier.entities.Location;
import com.example.gestionimmobilier.repositories.EcheancierLocationRepository;
import com.example.gestionimmobilier.repositories.LocationRepository;
import com.example.gestionimmobilier.services.NotificationService;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Component
@EnableScheduling
public class NotificationScheduler {

    private final LocationRepository locationRepository;
    private final EcheancierLocationRepository echeancierLocationRepository;
    private final NotificationService notificationService;

    public NotificationScheduler(LocationRepository locationRepository,
                                 EcheancierLocationRepository echeancierLocationRepository,
                                 NotificationService notificationService) {
        this.locationRepository = locationRepository;
        this.echeancierLocationRepository = echeancierLocationRepository;
        this.notificationService = notificationService;
    }

    /**
     * Tous les jours à 8h : Vérifier les baux qui expirent bientôt (30 jours)
     */
    @Scheduled(cron = "0 0 8 * * ?")
    public void checkExpiringBails() {
        LocalDate dateLimite = LocalDate.now().plusDays(30);
        List<Location> locations = locationRepository.findLocationsExpirantBientot(dateLimite);
        
        for (Location location : locations) {
            notificationService.notifyBailExpirant(location);
        }
    }

    /**
     * Tous les jours à 9h : Vérifier les loyers impayés
     */
    @Scheduled(cron = "0 0 9 * * ?")
    public void checkImpayes() {
        var impayes = echeancierLocationRepository.findImpayesEnRetard();
        
        for (var impaye : impayes) {
            notificationService.notifyLoyerImpaye(impaye);
        }
    }
}