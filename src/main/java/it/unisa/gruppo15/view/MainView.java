/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.view;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

/**
 * @brief Rappresenta la schermata principale dell'applicazione.
 *
 * Consente la navigazione tra le sezioni dedicate
 * alla gestione delle aule, dei docenti e delle prenotazioni.
 */
public class MainView {

    private BorderPane root;
    private Button btnAule;
    private Button btnDocenti;
    private Button btnPrenotazioni;

    /**
     * @brief Costruisce la schermata principale.
     */
    public MainView() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce il contenitore principale.
     * @return Contenitore della schermata.
     */
    public BorderPane getRoot() {
        return root;
    }

    /**
     * @brief Visualizza la sezione selezionata.
     * @param contenuto Contenuto da visualizzare.
     */
    public void mostraSezione(Node contenuto) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce il pulsante Aule.
     * @return Pulsante di accesso alla gestione aule.
     */
    public Button getBtnAule() {
        return btnAule;
    }

    /**
     * @brief Restituisce il pulsante Docenti.
     * @return Pulsante di accesso alla gestione docenti.
     */
    public Button getBtnDocenti() {
        return btnDocenti;
    }

    /**
     * @brief Restituisce il pulsante Prenotazioni.
     * @return Pulsante di accesso alla gestione prenotazioni.
     */
    public Button getBtnPrenotazioni() {
        return btnPrenotazioni;
    }

    /**
     * @brief Visualizza un messaggio di errore.
     * @param messaggio Testo dell'errore.
     */
    public void mostraErrore(String messaggio) {
        throw new UnsupportedOperationException();
    }
}