/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.controller;

import it.unisa.gruppo15.model.Archivio;
import it.unisa.gruppo15.model.GestioneAule;
import it.unisa.gruppo15.model.GestioneDocenti;
import it.unisa.gruppo15.model.GestionePrenotazioni;
import it.unisa.gruppo15.persistence.GestioneFile;
import it.unisa.gruppo15.view.AuleView;
import it.unisa.gruppo15.view.DocentiView;
import it.unisa.gruppo15.view.MainView;
import it.unisa.gruppo15.view.PrenotazioniView;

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
        caricaArchivio();

        GestioneAule gestioneAule = new GestioneAule(archivio);
        GestioneDocenti gestioneDocenti = new GestioneDocenti(archivio);
        GestionePrenotazioni gestionePrenotazioni = new GestionePrenotazioni(archivio);

        auleController = new AuleController(
                new AuleView(),
                gestioneAule,
                this::salvaArchivio
        );

        docentiController = new DocentiController(
                new DocentiView(),
                gestioneDocenti,
                this::salvaArchivio
        );

        prenotazioniController = new PrenotazioniController(
                new PrenotazioniView(),
                gestionePrenotazioni,
                gestioneAule,
                gestioneDocenti,
                this::salvaArchivio
        );

        auleController.inizializza();
        docentiController.inizializza();
        prenotazioniController.inizializza();

        configuraNavigazione();
    }

    /**
     * @brief Visualizza la sezione di gestione delle aule.
     */
    public void mostraAule() {
        view.mostraSezione(auleController.getView().getRoot());
    }

    /**
     * @brief Visualizza la sezione di gestione dei docenti.
     */
    public void mostraDocenti() {
        view.mostraSezione(docentiController.getView().getRoot());
    }

    /**
     * @brief Visualizza la sezione di gestione
     * delle prenotazioni.
     */
    public void mostraPrenotazioni() {
        prenotazioniController.aggiornaVista();
        view.mostraSezione(prenotazioniController.getView().getRoot());
    }

    /**
     * @brief Salva l'archivio corrente su file.
     */
    public void salvaArchivio() {
         try {
            gestioneFile.salva(archivio);
        } catch (RuntimeException e) {
            view.mostraErrore(e.getMessage());
        }
    }

    /**
     * @brief Carica l'archivio da file oppure crea
     * un archivio vuoto se il file non esiste.
     */
    private void caricaArchivio() {
        if (gestioneFile.esisteFile()) {
            try {
                archivio = gestioneFile.carica();

            } catch (ClassNotFoundException | RuntimeException e) {
                view.mostraErrore("Impossibile caricare l'archivio: " + e.getMessage());
                archivio = new Archivio();
            }

        } else {
            archivio = new Archivio();
        }
    }

    /**
     * @brief Configura gli eventi dei pulsanti
     * di navigazione della schermata principale.
     */
    private void configuraNavigazione() {
          view.getBtnAule().setOnAction(e -> mostraAule());

        view.getBtnDocenti().setOnAction(e -> mostraDocenti());

        view.getBtnPrenotazioni().setOnAction(e -> mostraPrenotazioni());
    }
}