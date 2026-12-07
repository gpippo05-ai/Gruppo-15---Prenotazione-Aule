/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.view;

import it.unisa.gruppo15.model.Aula;
import java.util.List;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

/**
 * @brief Rappresenta l'interfaccia grafica della gestione aule.
 *
 * Consente all'operatore di inserire, modificare,
 * cancellare, ricercare e visualizzare le aule.
 */
public class AuleView {

    private VBox root;
    private TableView<Aula> tabellaAule;

    private TextField campoCodice;
    private TextField campoNome;
    private TextField campoEdificio;
    private TextField campoPiano;
    private TextField campoCapienza;

    private TextField campoRicerca;
    private ComboBox<String> criterioRicerca;

    private Button btnInserisci;
    private Button btnModifica;
    private Button btnCancella;
    private Button btnCerca;

    /**
     * @brief Costruisce la schermata di gestione aule.
     */
    public AuleView() {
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
     * @return Aula contenente i dati acquisiti.
     */
    public Aula leggiDatiAula() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce l'aula selezionata nella tabella.
     * @return Aula selezionata oppure null.
     */
    public Aula getAulaSelezionata() {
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
     * @brief Aggiorna la tabella delle aule.
     * @param aule Lista delle aule da visualizzare.
     */
    public void aggiornaTabella(List<Aula> aule) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Compila i campi con i dati di un'aula.
     * @param aula Aula da visualizzare nei campi.
     */
    public void compilaCampi(Aula aula) {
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
