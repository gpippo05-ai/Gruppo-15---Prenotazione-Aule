/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.controller;

import it.unisa.gruppo15.model.Archivio;
import it.unisa.gruppo15.persistence.GestioneFile;
import it.unisa.gruppo15.view.MainView;

/**
 * @brief Controller principale dell'applicazione.
 *
 * Coordina l'inizializzazione del sistema,
 * la navigazione tra le sezioni e la persistenza dei dati.
 */
public class MainController {

    private MainView view;
    private Archivio archivio;
    private GestioneFile gestioneFile;

    private AuleController auleController;
    private DocentiController docentiController;
    private PrenotazioniController prenotazioniController;

    /**
     * @brief Costruisce il controller principale.
     * @param view Interfaccia grafica principale.
     * @param gestioneFile Gestore della persistenza.
     */
    public MainController(MainView view,
                          GestioneFile gestioneFile) {

        this.view = view;
        this.gestioneFile = gestioneFile;
    }

    /**
     * @brief Inizializza l'applicazione, carica l'archivio
     * e configura le View e i Controller.
     */
    public void inizializza() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Visualizza la sezione di gestione delle aule.
     */
    public void mostraAule() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Visualizza la sezione di gestione dei docenti.
     */
    public void mostraDocenti() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Visualizza la sezione di gestione
     * delle prenotazioni.
     */
    public void mostraPrenotazioni() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Salva l'archivio corrente su file.
     */
    public void salvaArchivio() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Carica l'archivio da file oppure crea
     * un archivio vuoto se il file non esiste.
     */
    private void caricaArchivio() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Configura gli eventi dei pulsanti
     * di navigazione della schermata principale.
     */
    private void configuraNavigazione() {
        throw new UnsupportedOperationException();
    }
}