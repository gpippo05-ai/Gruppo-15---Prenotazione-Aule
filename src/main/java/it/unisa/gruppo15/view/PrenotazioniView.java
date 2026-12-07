/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.view;

import it.unisa.gruppo15.model.Aula;
import it.unisa.gruppo15.model.Docente;
import it.unisa.gruppo15.model.Prenotazione;

import java.util.List;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;

/**
 * @brief Rappresenta l'interfaccia grafica della gestione prenotazioni.
 *
 * Consente l'inserimento, la cancellazione e la consultazione
 * delle prenotazioni e la ricerca delle aule disponibili.
 */
public class PrenotazioniView {

    private VBox root;

    private TableView<Prenotazione> tabellaPrenotazioni;
    private TableView<Aula> tabellaDisponibilita;

    private ComboBox<Aula> sceltaAula;
    private ComboBox<Docente> sceltaDocente;
    private ComboBox<String> tipoAttivita;

    private TextField campoNomeAttivita;

    private DatePicker dataInizio;
    private DatePicker dataFine;
    private TextField oraInizio;
    private TextField oraFine;

    private CheckBox ricorrente;
    private DatePicker termineRicorrenza;

    private ComboBox<Aula> filtroAula;
    private ComboBox<Docente> filtroDocente;

    private Button btnInserisci;
    private Button btnCancella;
    private Button btnCancellaSerie;
    private Button btnDisponibilita;
    private Button btnFiltra;

    /**
     * @brief Costruisce la schermata di gestione prenotazioni.
     */
    public PrenotazioniView() {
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
     * @brief Acquisisce i dati della prenotazione.
     * @return Prenotazione contenente i dati acquisiti.
     */
    public Prenotazione leggiDatiPrenotazione() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce la data e l'ora di inizio.
     * @return Inizio dell'intervallo.
     */
    public LocalDateTime getInizio() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce la data e l'ora di fine.
     * @return Fine dell'intervallo.
     */
    public LocalDateTime getFine() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Verifica se è stata selezionata la ricorrenza.
     * @return true se selezionata, false altrimenti.
     */
    public boolean isRicorrente() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce la data di termine della ricorrenza.
     * @return Data di termine selezionata.
     */
    public LocalDate getTermineRicorrenza() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce la prenotazione selezionata.
     * @return Prenotazione selezionata oppure null.
     */
    public Prenotazione getPrenotazioneSelezionata() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce l'aula selezionata come filtro.
     * @return Aula selezionata oppure null.
     */
    public Aula getFiltroAula() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce il docente selezionato come filtro.
     * @return Docente selezionato oppure null.
     */
    public Docente getFiltroDocente() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Aggiorna le aule selezionabili.
     * @param aule Lista delle aule registrate.
     */
    public void aggiornaAule(List<Aula> aule) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Aggiorna i docenti selezionabili.
     * @param docenti Lista dei docenti registrati.
     */
    public void aggiornaDocenti(List<Docente> docenti) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Aggiorna la tabella delle prenotazioni.
     * @param prenotazioni Lista delle prenotazioni da mostrare.
     */
    public void aggiornaTabella(List<Prenotazione> prenotazioni) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Visualizza le aule disponibili.
     * @param aule Lista delle aule disponibili.
     */
    public void mostraDisponibilita(List<Aula> aule) {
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
     * @brief Restituisce il pulsante Cancella.
     * @return Pulsante di cancellazione singola.
     */
    public Button getBtnCancella() {
        return btnCancella;
    }

    /**
     * @brief Restituisce il pulsante Cancella serie.
     * @return Pulsante di cancellazione della serie futura.
     */
    public Button getBtnCancellaSerie() {
        return btnCancellaSerie;
    }

    /**
     * @brief Restituisce il pulsante Disponibilita.
     * @return Pulsante di ricerca delle aule disponibili.
     */
    public Button getBtnDisponibilita() {
        return btnDisponibilita;
    }

    /**
     * @brief Restituisce il pulsante Filtra.
     * @return Pulsante di filtraggio delle prenotazioni.
     */
    public Button getBtnFiltra() {
        return btnFiltra;
    }
}
