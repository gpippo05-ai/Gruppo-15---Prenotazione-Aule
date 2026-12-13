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
import java.util.Optional;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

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
        root = new VBox(10);
    root.setPadding(new Insets(15));

    // Campi di inserimento
    campoEmail = new TextField();
    campoNome = new TextField();
    campoCognome = new TextField();

    campoEmail.setPromptText("Email");
    campoNome.setPromptText("Nome");
    campoCognome.setPromptText("Cognome");

    // Pulsanti
    btnInserisci = new Button("Inserisci");
    btnModifica = new Button("Modifica");
    btnCancella = new Button("Cancella");
    btnCerca = new Button("Cerca");

    // Tabella
    tabellaDocenti = new TableView<>();

    TableColumn<Docente, String> colEmail = new TableColumn<>("Email");
    colEmail.setCellValueFactory(
            new PropertyValueFactory<>("email")
    );

    TableColumn<Docente, String> colNome = new TableColumn<>("Nome");
    colNome.setCellValueFactory(
            new PropertyValueFactory<>("nome")
    );

    TableColumn<Docente, String> colCognome = new TableColumn<>("Cognome");
    colCognome.setCellValueFactory(
            new PropertyValueFactory<>("cognome")
    );

    tabellaDocenti.getColumns().addAll(
            colEmail, colNome, colCognome
    );

    // Sezione inserimento
    GridPane griglia = new GridPane();
    griglia.setHgap(10);
    griglia.setVgap(10);

    griglia.add(new Label("Email:"), 0, 0);
    griglia.add(campoEmail, 1, 0);

    griglia.add(new Label("Nome:"), 0, 1);
    griglia.add(campoNome, 1, 1);

    griglia.add(new Label("Cognome:"), 0, 2);
    griglia.add(campoCognome, 1, 2);

    // Sezione pulsanti
    HBox pulsanti = new HBox(10);
    pulsanti.getChildren().addAll(
            btnInserisci, btnModifica, btnCancella
    );
    
    // Sezione ricerca
    campoRicerca = new TextField();
    campoRicerca.setPromptText("Testo da cercare");

    criterioRicerca = new ComboBox<>();
    criterioRicerca.getItems().addAll(
            "Email", "Cognome"
    );
    criterioRicerca.setValue("Email");

    HBox ricerca = new HBox(10);
    ricerca.getChildren().addAll(
            criterioRicerca, campoRicerca, btnCerca
    );

    // Composizione schermata
    root.getChildren().addAll(
            new Label("Gestione Docenti"),
            griglia,
            pulsanti,
            ricerca,
            tabellaDocenti
    );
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
        String email = campoEmail.getText().trim();
    String nome = campoNome.getText().trim();
    String cognome = campoCognome.getText().trim();

    if (email.isEmpty() || nome.isEmpty() || cognome.isEmpty()) {
        throw new IllegalArgumentException(
                "Compilare tutti i campi."
        );
    }

    return new Docente(email, nome, cognome);
    }

    /**
     * @brief Restituisce il docente selezionato nella tabella.
     * @return Docente selezionato oppure null.
     */
    public Docente getDocenteSelezionato() {
       return tabellaDocenti.getSelectionModel().getSelectedItem();
    }

    /**
     * @brief Restituisce il testo della ricerca.
     * @return Valore da ricercare.
     */
    public String getTestoRicerca() {
        return campoRicerca.getText().trim();
    }

    /**
     * @brief Restituisce il criterio di ricerca selezionato.
     * @return Criterio di ricerca.
     */
    public String getCriterioRicerca() {
        return criterioRicerca.getValue();
    }

    /**
     * @brief Aggiorna la tabella dei docenti.
     * @param docenti Lista dei docenti da visualizzare.
     */
    public void aggiornaTabella(List<Docente> docenti) {
         tabellaDocenti.setItems(
            FXCollections.observableArrayList(docenti)
    );
    }

    /**
     * @brief Compila i campi con i dati di un docente.
     * @param docente Docente da visualizzare nei campi.
     */
    public void compilaCampi(Docente docente) {
         if (docente == null) {
        return;
    }

    campoEmail.setText(docente.getEmail());
    campoNome.setText(docente.getNome());
    campoCognome.setText(docente.getCognome());
    }

    /**
     * @brief Svuota i campi di inserimento dei dati.
     */
    public void pulisciCampi() {
       campoEmail.clear();
    campoNome.clear();
    campoCognome.clear();
    campoRicerca.clear();

    tabellaDocenti.getSelectionModel().clearSelection();
    }

    /**
     * @brief Visualizza un messaggio informativo.
     * @param messaggio Testo da visualizzare.
     */
    public void mostraMessaggio(String messaggio) {
       Alert alert = new Alert(Alert.AlertType.INFORMATION);

    alert.setTitle("Informazione");
    alert.setHeaderText(null);
    alert.setContentText(messaggio);

    alert.showAndWait();
    }

    /**
     * @brief Visualizza un messaggio di errore.
     * @param messaggio Descrizione dell'errore.
     */
    public void mostraErrore(String messaggio) {
        
    Alert alert = new Alert(Alert.AlertType.ERROR);

    alert.setTitle("Errore");
    alert.setHeaderText("Si è verificato un errore");
    alert.setContentText(messaggio);

    alert.showAndWait();
    }

    /**
     * @brief Richiede la conferma della cancellazione.
     * @return true se l'operatore conferma, false altrimenti.
     */
    public boolean confermaCancellazione() {
         Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

    alert.setTitle("Conferma cancellazione");
    alert.setHeaderText("Cancellare il docente selezionato?");
    alert.setContentText("Questa operazione non può essere annullata.");

    Optional<ButtonType> risultato = alert.showAndWait();

    return risultato.isPresent()
            && risultato.get() == ButtonType.OK;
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