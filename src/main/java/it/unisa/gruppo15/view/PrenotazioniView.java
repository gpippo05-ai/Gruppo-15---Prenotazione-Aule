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
import java.time.LocalTime;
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

    root = new VBox(10);
    root.setPadding(new Insets(15));

    // Scelta aula, docente e attività
    sceltaAula = new ComboBox<>();
    sceltaDocente = new ComboBox<>();
    tipoAttivita = new ComboBox<>();

    tipoAttivita.getItems().addAll(
            "Lezione", "Esame", "Ricevimento", "Altro"
    );

    sceltaAula.setPromptText("Seleziona aula");
    sceltaDocente.setPromptText("Seleziona docente");
    tipoAttivita.setPromptText("Tipo attività");

    // Nome attività
    campoNomeAttivita = new TextField();
    campoNomeAttivita.setPromptText("Nome attività");

    // Date e orari
    dataInizio = new DatePicker();
    dataFine = new DatePicker();

    oraInizio = new TextField();
    oraFine = new TextField();

    oraInizio.setPromptText("HH:mm");
    oraFine.setPromptText("HH:mm");

    // Ricorrenza
    ricorrente = new CheckBox("Prenotazione ricorrente");
    termineRicorrenza = new DatePicker();
    termineRicorrenza.setPromptText("Termine ricorrenza");

    // Pulsanti
    btnInserisci = new Button("Inserisci");
    btnCancella = new Button("Cancella");
    btnCancellaSerie = new Button("Cancella serie futura");
    btnDisponibilita = new Button("Cerca disponibilità");
    btnFiltra = new Button("Filtra");

    // Tabella prenotazioni
    tabellaPrenotazioni = new TableView<>();

    TableColumn<Prenotazione, Aula> colAula =
            new TableColumn<>("Aula");
    colAula.setCellValueFactory(
            new PropertyValueFactory<>("aula")
    );

    TableColumn<Prenotazione, Docente> colDocente =
            new TableColumn<>("Docente");
    colDocente.setCellValueFactory(
            new PropertyValueFactory<>("docente")
    );

    TableColumn<Prenotazione, String> colTipo =
            new TableColumn<>("Tipo attività");
    colTipo.setCellValueFactory(
            new PropertyValueFactory<>("tipoAttivita")
    );

    TableColumn<Prenotazione, String> colNome =
            new TableColumn<>("Nome attività");
    colNome.setCellValueFactory(
            new PropertyValueFactory<>("nomeAttivita")
    );

    TableColumn<Prenotazione, LocalDateTime> colInizio =
            new TableColumn<>("Inizio");
    colInizio.setCellValueFactory(
            new PropertyValueFactory<>("inizio")
    );

    TableColumn<Prenotazione, LocalDateTime> colFine =
            new TableColumn<>("Fine");
    colFine.setCellValueFactory(
            new PropertyValueFactory<>("fine")
    );

    tabellaPrenotazioni.getColumns().addAll(
            colAula, colDocente, colTipo,
            colNome, colInizio, colFine
    );

    // Tabella disponibilità
    tabellaDisponibilita = new TableView<>();

    TableColumn<Aula, String> colCodice =
            new TableColumn<>("Codice aula");
    colCodice.setCellValueFactory(
            new PropertyValueFactory<>("codice")
    );

    TableColumn<Aula, String> colNomeAula =
            new TableColumn<>("Nome aula");
    colNomeAula.setCellValueFactory(
            new PropertyValueFactory<>("nome")
    );

    TableColumn<Aula, Integer> colCapienza =
            new TableColumn<>("Capienza");
    colCapienza.setCellValueFactory(
            new PropertyValueFactory<>("capienza")
    );

    tabellaDisponibilita.getColumns().addAll(
            colCodice, colNomeAula, colCapienza
    );

    // Filtri
    filtroAula = new ComboBox<>();
    filtroDocente = new ComboBox<>();

    filtroAula.setPromptText("Tutte le aule");
    filtroDocente.setPromptText("Tutti i docenti");

    // Griglia dei dati
    GridPane griglia = new GridPane();
    griglia.setHgap(10);
    griglia.setVgap(10);

    griglia.add(new Label("Aula:"), 0, 0);
    griglia.add(sceltaAula, 1, 0);

    griglia.add(new Label("Docente:"), 0, 1);
    griglia.add(sceltaDocente, 1, 1);

    griglia.add(new Label("Tipo attività:"), 0, 2);
    griglia.add(tipoAttivita, 1, 2);

    griglia.add(new Label("Nome attività:"), 0, 3);
    griglia.add(campoNomeAttivita, 1, 3);

    griglia.add(new Label("Data inizio:"), 2, 0);
    griglia.add(dataInizio, 3, 0);

    griglia.add(new Label("Ora inizio:"), 2, 1);
    griglia.add(oraInizio, 3, 1);

    griglia.add(new Label("Data fine:"), 2, 2);
    griglia.add(dataFine, 3, 2);

    griglia.add(new Label("Ora fine:"), 2, 3);
    griglia.add(oraFine, 3, 3);

    griglia.add(ricorrente, 0, 4);
    griglia.add(termineRicorrenza, 1, 4);

    // Pulsanti principali
    HBox pulsanti = new HBox(10);
    pulsanti.getChildren().addAll(
            btnInserisci,
            btnCancella,
            btnCancellaSerie
    );

    // Ricerca disponibilità
    HBox disponibilita = new HBox(10);
    disponibilita.getChildren().addAll(btnDisponibilita);

    // Filtri
    HBox filtri = new HBox(10);
    filtri.getChildren().addAll(
            filtroAula,
            filtroDocente,
            btnFiltra
    );

    // Composizione schermata
    root.getChildren().addAll(
            new Label("Gestione Prenotazioni"),
            griglia,
            pulsanti,
            new Label("Filtra prenotazioni"),
            filtri,
            new Label("Prenotazioni registrate"),
            tabellaPrenotazioni,
            disponibilita,
            new Label("Aule disponibili"),
            tabellaDisponibilita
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
     * @brief Acquisisce i dati della prenotazione.
     * @return Prenotazione contenente i dati acquisiti.
     */
   public Prenotazione leggiDatiPrenotazione() {

    Aula aula = sceltaAula.getValue();
    Docente docente = sceltaDocente.getValue();
    String tipo = tipoAttivita.getValue();
    String nome = campoNomeAttivita.getText().trim();

    if (aula == null || docente == null || tipo == null || nome.isEmpty()) {
        throw new IllegalArgumentException(
                "Compilare tutti i campi della prenotazione."
        );
    }

    LocalDateTime inizio = getInizio();
    LocalDateTime fine = getFine();

    if (!fine.isAfter(inizio)) {
        throw new IllegalArgumentException(
                "La data e l'ora di fine devono essere successive all'inizio."
        );
    }

    return new Prenotazione(
            aula, docente, tipo, nome, inizio, fine
    );
}

    /**
     * @brief Restituisce la data e l'ora di inizio.
     * @return Inizio dell'intervallo.
     */
    public LocalDateTime getInizio() {
        if (dataInizio.getValue() == null) {
        throw new IllegalArgumentException(
                "Selezionare la data di inizio."
        );
    }

    try {
        LocalTime ora = LocalTime.parse(oraInizio.getText().trim());

        return LocalDateTime.of(dataInizio.getValue(), ora);

    } catch (Exception e) {
        throw new IllegalArgumentException(
                "Inserire un orario di inizio valido nel formato HH:mm."
        );
    }
    }

    /**
     * @brief Restituisce la data e l'ora di fine.
     * @return Fine dell'intervallo.
     */
    public LocalDateTime getFine() {
         if (dataFine.getValue() == null) {
        throw new IllegalArgumentException(
                "Selezionare la data di fine."
        );
    }

    try {
        LocalTime ora = LocalTime.parse(oraFine.getText().trim());

        return LocalDateTime.of(dataFine.getValue(), ora);

    } catch (Exception e) {
        throw new IllegalArgumentException(
                "Inserire un orario di fine valido nel formato HH:mm."
        );
    }
    }

    /**
     * @brief Verifica se è stata selezionata la ricorrenza.
     * @return true se selezionata, false altrimenti.
     */
    public boolean isRicorrente() {
         return ricorrente.isSelected();
    }

    /**
     * @brief Restituisce la data di termine della ricorrenza.
     * @return Data di termine selezionata.
     */
    public LocalDate getTermineRicorrenza() {
         if (!isRicorrente()) {
        return null;
    }

    if (termineRicorrenza.getValue() == null) {
        throw new IllegalArgumentException(
                "Selezionare il termine della ricorrenza."
        );
    }

    return termineRicorrenza.getValue();
    }

    /**
     * @brief Restituisce la prenotazione selezionata.
     * @return Prenotazione selezionata oppure null.
     */
    public Prenotazione getPrenotazioneSelezionata() {
        return tabellaPrenotazioni.getSelectionModel().getSelectedItem();
    }

    /**
     * @brief Restituisce l'aula selezionata come filtro.
     * @return Aula selezionata oppure null.
     */
    public Aula getFiltroAula() {
         return filtroAula.getValue();
    }

    /**
     * @brief Restituisce il docente selezionato come filtro.
     * @return Docente selezionato oppure null.
     */
    public Docente getFiltroDocente() {
         return filtroDocente.getValue();
    }

    /**
     * @brief Aggiorna le aule selezionabili.
     * @param aule Lista delle aule registrate.
     */
    public void aggiornaAule(List<Aula> aule) {
        sceltaAula.setItems(
            FXCollections.observableArrayList(aule)
    );

    filtroAula.setItems(
            FXCollections.observableArrayList(aule)
    );
    }

    /**
     * @brief Aggiorna i docenti selezionabili.
     * @param docenti Lista dei docenti registrati.
     */
    public void aggiornaDocenti(List<Docente> docenti) {
        sceltaDocente.setItems(
            FXCollections.observableArrayList(docenti)
    );

    filtroDocente.setItems(
            FXCollections.observableArrayList(docenti)
    );
    }

    /**
     * @brief Aggiorna la tabella delle prenotazioni.
     * @param prenotazioni Lista delle prenotazioni da mostrare.
     */
    public void aggiornaTabella(List<Prenotazione> prenotazioni) {
         tabellaPrenotazioni.setItems(
            FXCollections.observableArrayList(prenotazioni)
    );
    }

    /**
     * @brief Visualizza le aule disponibili.
     * @param aule Lista delle aule disponibili.
     */
    public void mostraDisponibilita(List<Aula> aule) {
         tabellaDisponibilita.setItems(
            FXCollections.observableArrayList(aule)
    );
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
    alert.setHeaderText("Cancellare la prenotazione selezionata?");
    alert.setContentText(
            "Confermare l'operazione?"
    );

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
