/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.controller;

import it.unisa.gruppo15.model.Aula;
import it.unisa.gruppo15.model.Docente;
import it.unisa.gruppo15.model.Prenotazione;
import it.unisa.gruppo15.model.GestionePrenotazioni;
import it.unisa.gruppo15.model.GestioneAule;
import it.unisa.gruppo15.model.GestioneDocenti;
import it.unisa.gruppo15.view.PrenotazioniView;

import java.util.ArrayList;
import java.util.List;
/**
 * @brief Controller della gestione delle prenotazioni.
 *
 * Coordina l'inserimento, la cancellazione, la consultazione
 * delle prenotazioni e la ricerca delle aule disponibili.
 */
public class PrenotazioniController {

    private PrenotazioniView view;
    private GestionePrenotazioni gestionePrenotazioni;
    private GestioneAule gestioneAule;
    private GestioneDocenti gestioneDocenti;
    private Runnable azioneSalvataggio;

    /**
     * @brief Costruisce il controller delle prenotazioni.
     * @param view Interfaccia grafica delle prenotazioni.
     * @param gestionePrenotazioni Gestore delle prenotazioni.
     * @param gestioneAule Gestore delle aule.
     * @param gestioneDocenti Gestore dei docenti.
     * @param azioneSalvataggio Azione di salvataggio.
     */
    public PrenotazioniController(
            PrenotazioniView view,
            GestionePrenotazioni gestionePrenotazioni,
            GestioneAule gestioneAule,
            GestioneDocenti gestioneDocenti,
            Runnable azioneSalvataggio) {

        this.view = view;
        this.gestionePrenotazioni = gestionePrenotazioni;
        this.gestioneAule = gestioneAule;
        this.gestioneDocenti = gestioneDocenti;
        this.azioneSalvataggio = azioneSalvataggio;
    }

    /**
     * @brief Configura la gestione degli eventi della View.
     */
    public void inizializza() {
        view.getBtnInserisci().setOnAction(e -> gestisciInserimento());
        view.getBtnCancella().setOnAction(e -> gestisciCancellazione());
        view.getBtnCancellaSerie().setOnAction(e -> gestisciCancellazioneSerie());
        view.getBtnDisponibilita().setOnAction(e -> gestisciRicercaDisponibilita());
        view.getBtnFiltra().setOnAction(e -> gestisciFiltro());

        aggiornaVista();
    }

    /**
     * @brief Aggiorna le prenotazioni, le aule e i docenti
     * visualizzati nella View.
     */
    public void aggiornaVista() {
        view.aggiornaTabella(gestionePrenotazioni.getPrenotazioni());

        view.aggiornaAule(gestioneAule.getAule());

        view.aggiornaDocenti(gestioneDocenti.getDocenti());
    }

    /**
     * @brief Restituisce la View associata.
     * @return Interfaccia grafica delle prenotazioni.
     */
    public PrenotazioniView getView() {
        return view;
    }

    /**
     * @brief Gestisce l'inserimento di una prenotazione
     * singola oppure ricorrente.
     */
    private void gestisciInserimento() {
        try {
            Prenotazione prenotazione = view.leggiDatiPrenotazione();

            if (view.isRicorrente()) {
                gestionePrenotazioni.inserisciRicorrente(
                        prenotazione,
                        view.getTermineRicorrenza()
                );
            } else {
                gestionePrenotazioni.inserisciPrenotazione(prenotazione);
            }

            azioneSalvataggio.run();
            aggiornaVista();

            view.mostraMessaggio("Prenotazione inserita correttamente.");

        } catch (IllegalArgumentException e) {
            view.mostraErrore(e.getMessage());
        }
    }

    /**
     * @brief Gestisce la cancellazione di una prenotazione.
     */
    private void gestisciCancellazione() {
        Prenotazione selezionata = view.getPrenotazioneSelezionata();

        if (selezionata == null) {
            view.mostraErrore("Seleziona una prenotazione da cancellare.");
            return;
        }

        if (!view.confermaCancellazione()) {
            return;
        }

        try {
            gestionePrenotazioni.cancellaPrenotazione(selezionata.getId());

            azioneSalvataggio.run();
            aggiornaVista();

            view.mostraMessaggio("Prenotazione cancellata correttamente.");

        } catch (IllegalArgumentException e) {
            view.mostraErrore(e.getMessage());
        }
    }

    /**
     * @brief Gestisce la cancellazione delle prenotazioni
     * future appartenenti a una serie ricorrente.
     */
    private void gestisciCancellazioneSerie() {
        Prenotazione selezionata = view.getPrenotazioneSelezionata();

        if (selezionata == null) {
            view.mostraErrore("Seleziona una prenotazione della serie.");
            return;
        }

        if (selezionata.getIdSerie() == null) {
            view.mostraErrore("La prenotazione selezionata non appartiene a una serie ricorrente.");
            return;
        }

        if (!view.confermaCancellazione()) {
            return;
        }

        try {
            int cancellate = gestionePrenotazioni.cancellaSerieFutura(
                    selezionata.getIdSerie()
            );

            if (cancellate > 0) {
                azioneSalvataggio.run();
                aggiornaVista();
            }

            view.mostraMessaggio(
                    "Prenotazioni future cancellate: " + cancellate
            );

        } catch (IllegalArgumentException e) {
            view.mostraErrore(e.getMessage());
        }
    }

    /**
     * @brief Gestisce la ricerca delle aule disponibili.
     */
    private void gestisciRicercaDisponibilita() {
          try {
            List<Aula> disponibili = gestionePrenotazioni.cercaAuleDisponibili(
                    view.getInizio(),
                    view.getFine()
            );

            view.mostraDisponibilita(disponibili);

        } catch (IllegalArgumentException e) {
            view.mostraErrore(e.getMessage());
        }
    }

    /**
     * @brief Gestisce il filtraggio delle prenotazioni.
     */
    private void gestisciFiltro() {
         Aula aula = view.getFiltroAula();
        Docente docente = view.getFiltroDocente();

        List<Prenotazione> risultato =
                gestionePrenotazioni.getPrenotazioni();

        if (aula != null) {
            risultato = gestionePrenotazioni.filtraPerAula(
                    aula.getCodice()
            );
        }

        if (docente != null) {

            List<Prenotazione> filtrate = new ArrayList<>();

            for (Prenotazione p : risultato) {

                if (p.getDocente().getEmail().equalsIgnoreCase(
                        docente.getEmail())) {

                    filtrate.add(p);
                }
            }

            risultato = filtrate;
        }

        view.aggiornaTabella(risultato);
    }
    
}
