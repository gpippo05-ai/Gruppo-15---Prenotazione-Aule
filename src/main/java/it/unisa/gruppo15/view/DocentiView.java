/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.view;

import it.unisa.gruppo15.model.Docente;
import java.util.List;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/**
 * @brief Rappresenta l'interfaccia grafica della gestione docenti.
 *
 * Consente all'operatore di inserire, modificare,
 * cancellare, ricercare e visualizzare i docenti.
 */
public class DocentiView {

    private VBox root;
    private TableView<Docente> tabellaDocenti;

    private TextField campoEmail;
    private TextField campoNome;
    private TextField campoCognome;

    private TextField campoRicerca;
    private ComboBox<String> criterioRicerca;

    private Button btnInserisci;
    private Button btnModifica;
    private Button btnCancella;
    private Button btnCerca;

    /**
     * @brief Costruisce la schermata di gestione docenti.
     */
    public DocentiView() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce il contenitore della schermata.
     * @return Contenitore principale.
     */
    public VBox getRoot() {
        return root;
    }

    /**
     * @brief Acquisisce i dati inseriti dall'operatore.
     * @return Docente contenente i dati acquisiti.
     */
    public Docente leggiDatiDocente() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce il docente selezionato nella tabella.
     * @return Docente selezionato oppure null.
     */
    public Docente getDocenteSelezionato() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce il testo della ricerca.
     * @return Valore da ricercare.
     */
    public String getTestoRicerca() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce il criterio di ricerca selezionato.
     * @return Criterio di ricerca.
     */
    public String getCriterioRicerca() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Aggiorna la tabella dei docenti.
     * @param docenti Lista dei docenti da visualizzare.
     */
    public void aggiornaTabella(List<Docente> docenti) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Compila i campi con i dati di un docente.
     * @param docente Docente da visualizzare nei campi.
     */
    public void compilaCampi(Docente docente) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Svuota i campi di inserimento dei dati.
     */
    public void pulisciCampi() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Visualizza un messaggio informativo.
     * @param messaggio Testo da visualizzare.
     */
    public void mostraMessaggio(String messaggio) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Visualizza un messaggio di errore.
     * @param messaggio Descrizione dell'errore.
     */
    public void mostraErrore(String messaggio) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Richiede la conferma della cancellazione.
     * @return true se l'operatore conferma, false altrimenti.
     */
    public boolean confermaCancellazione() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce il pulsante Inserisci.
     * @return Pulsante di inserimento.
     */
    public Button getBtnInserisci() {
        return btnInserisci;
    }

    /**
     * @brief Restituisce il pulsante Modifica.
     * @return Pulsante di modifica.
     */
    public Button getBtnModifica() {
        return btnModifica;
    }

    /**
     * @brief Restituisce il pulsante Cancella.
     * @return Pulsante di cancellazione.
     */
    public Button getBtnCancella() {
        return btnCancella;
    }

    /**
     * @brief Restituisce il pulsante Cerca.
     * @return Pulsante di ricerca.
     */
    public Button getBtnCerca() {
        return btnCerca;
    }
}