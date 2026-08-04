package com.example.gestionimmobilier.services;

import com.example.gestionimmobilier.entities.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class NotificationService {

    private final EmailService emailService;
    private final ClientService clientService;

    @Value("${app.email.from}")
    private String fromEmail;

    @Value("${app.email.admin}")
    private String adminEmail;

    public NotificationService(EmailService emailService, ClientService clientService) {
        this.emailService = emailService;
        this.clientService = clientService;
    }

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    
    /**
     * Notifier qu'un loyer a été payé
     */
    public void notifyLoyerPaye(EcheancierLocation echeance) {
        Location location = echeance.getLocation();
        Client locataire = location.getLocataire();
        
        if (locataire.getEmail() != null && !locataire.getEmail().isEmpty()) {
            String subject = "✅ Loyer payé - " + echeance.getMoisAnnee().format(DATE_FORMATTER);
            
            String body = String.format("""
                Bonjour %s %s,
                
                Nous vous confirmons la réception du paiement du loyer pour le mois %s.
                
                Bien : %s
                Adresse : %s
                Montant : %.2f €
                Date de paiement : %s
                
                Merci pour votre confiance.
                
                Cordialement,
                Votre agence immobilière
                """,
                locataire.getPrenom() != null ? locataire.getPrenom() : "",
                locataire.getNom(),
                echeance.getMoisAnnee().format(DATE_FORMATTER),
                location.getBien().getReference(),
                location.getBien().getAdresse(),
                echeance.getMontantDu(),
                LocalDate.now().format(DATE_FORMATTER)
            );
            
            emailService.sendSimpleEmail(locataire.getEmail(), subject, body);
        }
    }

    /**
     * Notifier un locataire d'un loyer impayé
     */
    public void notifyLoyerImpaye(EcheancierLocation echeance) {
        Location location = echeance.getLocation();
        Client locataire = location.getLocataire();
        
        if (locataire.getEmail() != null && !locataire.getEmail().isEmpty()) {
            String subject = "🔴 Relance de loyer impayé - " + echeance.getMoisAnnee().format(DATE_FORMATTER);
            
            String body = String.format("""
                Bonjour %s %s,
                
                Nous vous informons que le loyer du mois %s pour le bien %s,
                situé à %s, n'a pas encore été réglé.
                
                Montant dû : %.2f €
                Date d'échéance : %s
                
                Merci de régulariser votre situation dans les plus brefs délais.
                
                Cordialement,
                Votre agence immobilière
                """,
                locataire.getPrenom() != null ? locataire.getPrenom() : "",
                locataire.getNom(),
                echeance.getMoisAnnee().format(DATE_FORMATTER),
                location.getBien().getReference(),
                location.getBien().getAdresse(),
                echeance.getMontantDu(),
                echeance.getMoisAnnee().format(DATE_FORMATTER)
            );
            
            emailService.sendSimpleEmail(locataire.getEmail(), subject, body);
        }
    }

    /**
     * Notifier le client que son offre a été acceptée
     */
    public void notifyOffreAcceptee(Vente vente) {
        Client acquereur = vente.getAcquereur();
        
        if (acquereur.getEmail() != null && !acquereur.getEmail().isEmpty()) {
            String subject = "✅ Offre acceptée - Bien " + vente.getBien().getReference();
            
            String body = String.format("""
                Bonjour %s %s,
                
                Félicitations ! Votre offre pour le bien %s,
                situé à %s, a été acceptée.
                
                Prix final : %.2f €
                Date de l'offre : %s
                
                Nous vous contacterons pour la suite de la procédure.
                
                Cordialement,
                Votre agence immobilière
                """,
                acquereur.getPrenom() != null ? acquereur.getPrenom() : "",
                acquereur.getNom(),
                vente.getBien().getReference(),
                vente.getBien().getAdresse(),
                vente.getPrixFinal(),
                vente.getDateOffre().format(DATE_FORMATTER)
            );
            
            emailService.sendSimpleEmail(acquereur.getEmail(), subject, body);
        }
    }

    /**
     * Notifier qu'un bien a été vendu
     */
    public void notifyBienVendu(Bien bien, Vente vente) {
        // Notifier le propriétaire
        Client proprietaire = bien.getProprietaire();
        if (proprietaire.getEmail() != null && !proprietaire.getEmail().isEmpty()) {
            String subject = "🏠 Votre bien a été vendu !";
            
            String body = String.format("""
                Bonjour %s %s,
                
                Félicitations ! Votre bien %s,
                situé à %s, a été vendu pour un montant de %.2f €.
                
                Date de la vente : %s
                
                Nous vous recontacterons pour la suite des démarches.
                
                Cordialement,
                Votre agence immobilière
                """,
                proprietaire.getPrenom() != null ? proprietaire.getPrenom() : "",
                proprietaire.getNom(),
                bien.getReference(),
                bien.getAdresse(),
                vente.getPrixFinal(),
                vente.getDateActe() != null ? vente.getDateActe().format(DATE_FORMATTER) : "non renseignée"
            );
            
            emailService.sendSimpleEmail(proprietaire.getEmail(), subject, body);
        }
        
        // Notifier l'agent
        if (bien.getAgent() != null && bien.getAgent().getEmail() != null) {
            String subject = "🏠 Bien vendu - " + bien.getReference();
            
            String body = String.format("""
                Bonjour %s,
                
                Le bien %s a été vendu.
                Prix : %.2f €
                Commission : %.2f €
                
                Félicitations pour cette vente !
                """,
                bien.getAgent().getNom(),
                bien.getReference(),
                vente.getPrixFinal(),
                vente.getCommission() != null ? vente.getCommission() : 0.0
            );
            
            emailService.sendSimpleEmail(bien.getAgent().getEmail(), subject, body);
        }
    }

    /**
     * Notifier qu'un bien a été loué
     */
    public void notifyBienLoue(Bien bien, Location location) {
        // Notifier le propriétaire
        Client proprietaire = bien.getProprietaire();
        if (proprietaire.getEmail() != null && !proprietaire.getEmail().isEmpty()) {
            String subject = "🏢 Votre bien est maintenant loué";
            
            String body = String.format("""
                Bonjour %s %s,
                
                Votre bien %s,
                situé à %s, a été loué pour un montant de %.2f € par mois.
                
                Locataire : %s %s
                Date de début : %s
                
                Cordialement,
                Votre agence immobilière
                """,
                proprietaire.getPrenom() != null ? proprietaire.getPrenom() : "",
                proprietaire.getNom(),
                bien.getReference(),
                bien.getAdresse(),
                location.getLoyerMensuel(),
                location.getLocataire().getNom(),
                location.getLocataire().getPrenom() != null ? location.getLocataire().getPrenom() : "",
                location.getDateDebut().format(DATE_FORMATTER)
            );
            
            emailService.sendSimpleEmail(proprietaire.getEmail(), subject, body);
        }
    }

    /**
     * Notifier qu'un bail expire bientôt
     */
    public void notifyBailExpirant(Location location) {
        Client locataire = location.getLocataire();
        if (locataire.getEmail() != null && !locataire.getEmail().isEmpty()) {
            String subject = "⏳ Votre bail expire bientôt";
            
            String body = String.format("""
                Bonjour %s %s,
                
                Nous vous informons que votre bail pour le bien %s,
                situé à %s, expire le %s.
                
                N'hésitez pas à nous contacter pour discuter d'un renouvellement.
                
                Cordialement,
                Votre agence immobilière
                """,
                locataire.getPrenom() != null ? locataire.getPrenom() : "",
                locataire.getNom(),
                location.getBien().getReference(),
                location.getBien().getAdresse(),
                location.getDateFin().format(DATE_FORMATTER)
            );
            
            emailService.sendSimpleEmail(locataire.getEmail(), subject, body);
        }
    }

    /**
     * Notifier la création d'un nouveau client
     */
    public void notifyNewClient(Client client) {
        String subject = "👤 Nouveau client enregistré";
        
        String body = String.format("""
            Bonjour,
            
            Un nouveau client a été enregistré :
            
            Nom : %s %s
            Email : %s
            Téléphone : %s
            Type : %s
            
            Cordialement,
            Votre agence immobilière
            """,
            client.getNom(),
            client.getPrenom() != null ? client.getPrenom() : "",
            client.getEmail(),
            client.getTelephone() != null ? client.getTelephone() : "Non renseigné",
            client.getTypeClient()
        );
        
        emailService.sendSimpleEmail(adminEmail, subject, body);
    }
}