/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.controller;

import it.unisa.gruppo15.model.GestionePrenotazioni;
import it.unisa.gruppo15.model.GestioneAule;
import it.unisa.gruppo15.model.GestioneDocenti;
import it.unisa.gruppo15.view.PrenotazioniView;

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
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Aggiorna le prenotazioni, le aule e i docenti
     * visualizzati nella View.
     */
    public void aggiornaVista() {
        throw new UnsupportedOperationException();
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
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Gestisce la cancellazione di una prenotazione.
     */
    private void gestisciCancellazione() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Gestisce la cancellazione delle prenotazioni
     * future appartenenti a una serie ricorrente.
     */
    private void gestisciCancellazioneSerie() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Gestisce la ricerca delle aule disponibili.
     */
    private void gestisciRicercaDisponibilita() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Gestisce il filtraggio delle prenotazioni.
     */
    private void gestisciFiltro() {
        throw new UnsupportedOperationException();
    }
}
