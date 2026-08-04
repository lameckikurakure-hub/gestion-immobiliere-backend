package com.example.gestionimmobilier.services;

import com.example.gestionimmobilier.entities.*;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class PdfGenerationService {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    /**
     * Générer un contrat de vente
     */
    public byte[] generateContratVente(Vente vente) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        
        try {
            PdfWriter writer = new PdfWriter(outputStream);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc, PageSize.A4);
            document.setMargins(50, 50, 50, 50);

            // Titre
            Paragraph title = new Paragraph("CONTRAT DE VENTE IMMOBILIÈRE")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontSize(18)
                    .setBold();
            document.add(title);

            document.add(new Paragraph(" ")); // Espace

            // Référence
            document.add(new Paragraph("Référence : " + vente.getBien().getReference())
                    .setTextAlignment(TextAlignment.RIGHT));

            document.add(new Paragraph("Date : " + vente.getDateOffre().format(DATE_TIME_FORMATTER))
                    .setTextAlignment(TextAlignment.RIGHT));

            document.add(new Paragraph(" "));

            // Information sur le bien
            document.add(new Paragraph("ARTICLE 1 : DÉSIGNATION DU BIEN")
                    .setFontSize(14)
                    .setBold());
            document.add(new Paragraph("Le bien immobilier objet de la présente vente est désigné comme suit :"));
            document.add(new Paragraph("   - Type : " + vente.getBien().getTypeBien()));
            document.add(new Paragraph("   - Adresse : " + vente.getBien().getAdresse()));
            document.add(new Paragraph("   - Code Postal : " + vente.getBien().getCodePostal() + " - " + vente.getBien().getVille()));
            document.add(new Paragraph("   - Surface : " + vente.getBien().getSurfaceM2() + " m²"));
            if (vente.getBien().getNombrePieces() != null) {
                document.add(new Paragraph("   - Nombre de pièces : " + vente.getBien().getNombrePieces()));
            }
            if (vente.getBien().getDpe() != null) {
                document.add(new Paragraph("   - DPE : " + vente.getBien().getDpe()));
            }

            document.add(new Paragraph(" "));

            // Informations sur les parties
            document.add(new Paragraph("ARTICLE 2 : PARTIES")
                    .setFontSize(14)
                    .setBold());

            document.add(new Paragraph("Vendeur : " + vente.getBien().getProprietaire().getNom() + " " +
                    (vente.getBien().getProprietaire().getPrenom() != null ? vente.getBien().getProprietaire().getPrenom() : "")));
            document.add(new Paragraph("   - Adresse : " + vente.getBien().getProprietaire().getAdresse()));
            document.add(new Paragraph("   - Email : " + vente.getBien().getProprietaire().getEmail()));

            document.add(new Paragraph(" "));

            document.add(new Paragraph("Acquéreur : " + vente.getAcquereur().getNom() + " " +
                    (vente.getAcquereur().getPrenom() != null ? vente.getAcquereur().getPrenom() : "")));
            document.add(new Paragraph("   - Adresse : " + vente.getAcquereur().getAdresse()));
            document.add(new Paragraph("   - Email : " + vente.getAcquereur().getEmail()));

            document.add(new Paragraph(" "));

            // Informations financières
            document.add(new Paragraph("ARTICLE 3 : PRIX ET CONDITIONS DE PAIEMENT")
                    .setFontSize(14)
                    .setBold());

            document.add(new Paragraph("Le prix de vente est fixé à : " + String.format("%,.2f", vente.getPrixFinal()) + " €"));

            if (vente.getCommission() != null && vente.getCommission() > 0) {
                document.add(new Paragraph("Commission d'agence : " + String.format("%,.2f", vente.getCommission()) + " €"));
            }

            document.add(new Paragraph("Date de signature de l'acte : " +
                    (vente.getDateActe() != null ? vente.getDateActe().format(DATE_FORMATTER) : "À déterminer")));

            document.add(new Paragraph(" "));

            // Statut
            document.add(new Paragraph("ARTICLE 4 : STATUT DE LA VENTE")
                    .setFontSize(14)
                    .setBold());
            document.add(new Paragraph("Statut actuel : " + vente.getStatut()));

            if (vente.getDateCompromis() != null) {
                document.add(new Paragraph("Date du compromis : " + vente.getDateCompromis().format(DATE_FORMATTER)));
            }

            document.add(new Paragraph(" "));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Fait à ________________, le " + LocalDate.now().format(DATE_FORMATTER)));

            document.add(new Paragraph(" "));
            document.add(new Paragraph(" "));

            // Signature
            Table signatureTable = new Table(UnitValue.createPercentArray(new float[]{50, 50}));
            signatureTable.setWidth(UnitValue.createPercentValue(100));

            Cell vendeurCell = new Cell().add(new Paragraph("Signature du Vendeur"))
                    .setBorder(Border.NO_BORDER);
            Cell acquereurCell = new Cell().add(new Paragraph("Signature de l'Acquéreur"))
                    .setBorder(Border.NO_BORDER);

            signatureTable.addCell(vendeurCell);
            signatureTable.addCell(acquereurCell);

            document.add(signatureTable);

            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la génération du PDF de vente", e);
        }

        return outputStream.toByteArray();
    }

    /**
     * Générer un bail de location
     */
    public byte[] generateBailLocation(Location location) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        
        try {
            PdfWriter writer = new PdfWriter(outputStream);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc, PageSize.A4);
            document.setMargins(50, 50, 50, 50);

            // Titre
            Paragraph title = new Paragraph("BAIL DE LOCATION")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontSize(18)
                    .setBold();
            document.add(title);

            document.add(new Paragraph(" "));

            // Référence
            document.add(new Paragraph("Référence : " + location.getBien().getReference())
                    .setTextAlignment(TextAlignment.RIGHT));

            document.add(new Paragraph("Date : " + location.getDateCreation().format(DATE_TIME_FORMATTER))
                    .setTextAlignment(TextAlignment.RIGHT));

            document.add(new Paragraph(" "));

            // Informations sur le bien
            document.add(new Paragraph("ARTICLE 1 : DÉSIGNATION DU BIEN LOUÉ")
                    .setFontSize(14)
                    .setBold());
            document.add(new Paragraph("Le bien immobilier objet de la présente location est désigné comme suit :"));
            document.add(new Paragraph("   - Type : " + location.getBien().getTypeBien()));
            document.add(new Paragraph("   - Adresse : " + location.getBien().getAdresse()));
            document.add(new Paragraph("   - Ville : " + location.getBien().getVille()));
            document.add(new Paragraph("   - Surface : " + location.getBien().getSurfaceM2() + " m²"));

            document.add(new Paragraph(" "));

            // Parties
            document.add(new Paragraph("ARTICLE 2 : PARTIES")
                    .setFontSize(14)
                    .setBold());

            document.add(new Paragraph("Bailleur (Propriétaire) : " + location.getBailleur().getNom() + " " +
                    (location.getBailleur().getPrenom() != null ? location.getBailleur().getPrenom() : "")));
            document.add(new Paragraph("   - Email : " + location.getBailleur().getEmail()));

            document.add(new Paragraph(" "));

            document.add(new Paragraph("Locataire : " + location.getLocataire().getNom() + " " +
                    (location.getLocataire().getPrenom() != null ? location.getLocataire().getPrenom() : "")));
            document.add(new Paragraph("   - Email : " + location.getLocataire().getEmail()));

            document.add(new Paragraph(" "));

            // Conditions du bail
            document.add(new Paragraph("ARTICLE 3 : CONDITIONS DU BAIL")
                    .setFontSize(14)
                    .setBold());

            document.add(new Paragraph("   - Date de début : " + location.getDateDebut().format(DATE_FORMATTER)));
            document.add(new Paragraph("   - Date de fin : " + location.getDateFin().format(DATE_FORMATTER)));
            document.add(new Paragraph("   - Durée : " + location.getDureeMois() + " mois"));

            document.add(new Paragraph(" "));

            document.add(new Paragraph("ARTICLE 4 : MONTANT DU LOYER ET CHARGES")
                    .setFontSize(14)
                    .setBold());

            document.add(new Paragraph("   - Loyer mensuel : " + String.format("%,.2f", location.getLoyerMensuel()) + " €"));
            document.add(new Paragraph("   - Charges mensuelles : " + String.format("%,.2f", location.getChargesMensuelles()) + " €"));
            document.add(new Paragraph("   - Total mensuel : " + String.format("%,.2f", location.getLoyerMensuel() + location.getChargesMensuelles()) + " €"));
            document.add(new Paragraph("   - Dépôt de garantie : " + String.format("%,.2f", location.getDepotGarantie()) + " €"));

            document.add(new Paragraph(" "));

            document.add(new Paragraph("ARTICLE 5 : STATUT")
                    .setFontSize(14)
                    .setBold());
            document.add(new Paragraph("Statut actuel du bail : " + location.getStatut()));

            document.add(new Paragraph(" "));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Fait à ________________, le " + LocalDate.now().format(DATE_FORMATTER)));

            document.add(new Paragraph(" "));
            document.add(new Paragraph(" "));

            // Signature
            Table signatureTable = new Table(UnitValue.createPercentArray(new float[]{50, 50}));
            signatureTable.setWidth(UnitValue.createPercentValue(100));

            Cell bailleurCell = new Cell().add(new Paragraph("Signature du Bailleur"))
                    .setBorder(Border.NO_BORDER);
            Cell locataireCell = new Cell().add(new Paragraph("Signature du Locataire"))
                    .setBorder(Border.NO_BORDER);

            signatureTable.addCell(bailleurCell);
            signatureTable.addCell(locataireCell);

            document.add(signatureTable);

            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la génération du PDF de bail", e);
        }

        return outputStream.toByteArray();
    }

    /**
     * Générer une quittance de loyer
     */
    public byte[] generateQuittanceLoyer(EcheancierLocation echeance) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        
        try {
            PdfWriter writer = new PdfWriter(outputStream);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc, PageSize.A4);
            document.setMargins(50, 50, 50, 50);

            // En-tête
            Paragraph header = new Paragraph("QUITTANCE DE LOYER")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontSize(18)
                    .setBold();
            document.add(header);

            document.add(new Paragraph(" ")
                    .setTextAlignment(TextAlignment.CENTER));

            document.add(new Paragraph("Référence : " + echeance.getLocation().getBien().getReference())
                    .setTextAlignment(TextAlignment.RIGHT));

            document.add(new Paragraph(" "));

            // Informations
            document.add(new Paragraph("Le bailleur, " + echeance.getLocation().getBailleur().getNom() + " " +
                    (echeance.getLocation().getBailleur().getPrenom() != null ? echeance.getLocation().getBailleur().getPrenom() : "")))
                    .setFontSize(12);

            document.add(new Paragraph("reconnaît avoir reçu du locataire, " + echeance.getLocation().getLocataire().getNom() + " " +
                    (echeance.getLocation().getLocataire().getPrenom() != null ? echeance.getLocation().getLocataire().getPrenom() : "")));

            document.add(new Paragraph(" "));

            // Tableau des montants
            Table table = new Table(UnitValue.createPercentArray(new float[]{60, 40}));
            table.setWidth(UnitValue.createPercentValue(100));

            table.addCell(new Cell().add(new Paragraph("Période"))
                    .setBackgroundColor(ColorConstants.LIGHT_GRAY)
                    .setBold());
            table.addCell(new Cell().add(new Paragraph("Montant"))
                    .setBackgroundColor(ColorConstants.LIGHT_GRAY)
                    .setBold());

            table.addCell(new Cell().add(new Paragraph(echeance.getMoisAnnee().format(DATE_FORMATTER))));
            table.addCell(new Cell().add(new Paragraph(String.format("%,.2f €", echeance.getMontantDu()))));

            document.add(table);

            document.add(new Paragraph(" "));

            document.add(new Paragraph("Montant total réglé : " + String.format("%,.2f", echeance.getMontantDu()) + " €")
                    .setBold());

            document.add(new Paragraph(" "));

            // Détails du paiement
            document.add(new Paragraph("Détails du paiement :"));
            document.add(new Paragraph("   - Date de paiement : " + (echeance.getDatePaiement() != null ?
                    echeance.getDatePaiement().format(DATE_FORMATTER) : "Non renseignée")));
            document.add(new Paragraph("   - Période concernée : " + echeance.getMoisAnnee().format(DATE_FORMATTER)));

            document.add(new Paragraph(" "));

            // Informations du bien
            document.add(new Paragraph("Bien concerné :"));
            document.add(new Paragraph("   - Adresse : " + echeance.getLocation().getBien().getAdresse()));
            document.add(new Paragraph("   - Code Postal : " + echeance.getLocation().getBien().getCodePostal() + " - " +
                    echeance.getLocation().getBien().getVille()));

            document.add(new Paragraph(" "));
            document.add(new Paragraph(" "));
            document.add(new Paragraph("Fait à ________________, le " + LocalDate.now().format(DATE_FORMATTER)));

            document.add(new Paragraph(" "));
            document.add(new Paragraph(" "));

            // Signature
            document.add(new Paragraph("Signature du Bailleur : _______________________________"));

            document.add(new Paragraph(" "));

            document.add(new Paragraph("Cachet de l'agence :"));

            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la génération de la quittance de loyer", e);
        }

        return outputStream.toByteArray();
    }

    /**
     * Générer une quittance simplifiée pour une vente
     */
    public byte[] generateQuittanceVente(Vente vente) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        
        try {
            PdfWriter writer = new PdfWriter(outputStream);
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc, PageSize.A4);
            document.setMargins(50, 50, 50, 50);

            document.add(new Paragraph("QUITTANCE D'ACOMPTE - VENTE")
                    .setTextAlignment(TextAlignment.CENTER)
                    .setFontSize(18)
                    .setBold());

            document.add(new Paragraph(" "));

            document.add(new Paragraph("Le vendeur, " + vente.getBien().getProprietaire().getNom() + " " +
                    (vente.getBien().getProprietaire().getPrenom() != null ? vente.getBien().getProprietaire().getPrenom() : "")));

            document.add(new Paragraph("reconnaît avoir reçu de l'acquéreur, " + vente.getAcquereur().getNom() + " " +
                    (vente.getAcquereur().getPrenom() != null ? vente.getAcquereur().getPrenom() : "")));

            document.add(new Paragraph(" "));

            document.add(new Paragraph("la somme de " + String.format("%,.2f", vente.getPrixFinal()) + " €"));

            document.add(new Paragraph(" "));

            document.add(new Paragraph("à titre d'acompte pour l'achat du bien situé au : " +
                    vente.getBien().getAdresse() + ", " + vente.getBien().getVille()));

            document.add(new Paragraph(" "));
            document.add(new Paragraph(" "));

            document.add(new Paragraph("Fait à ________________, le " + LocalDate.now().format(DATE_FORMATTER)));

            document.add(new Paragraph(" "));
            document.add(new Paragraph(" "));

            document.add(new Paragraph("Signature du Vendeur : _______________________________"));
            document.add(new Paragraph("Signature de l'Acquéreur : _______________________________"));

            document.close();
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la génération de la quittance de vente", e);
        }

        return outputStream.toByteArray();
    }
}