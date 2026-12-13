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
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;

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

    root = new VBox(10);
    root.setPadding(new Insets(15));

    // Campi di inserimento
    campoCodice = new TextField();
    campoNome = new TextField();
    campoEdificio = new TextField();
    campoPiano = new TextField();
    campoCapienza = new TextField();

    campoCodice.setPromptText("Codice");
    campoNome.setPromptText("Nome aula");
    campoEdificio.setPromptText("Edificio");
    campoPiano.setPromptText("Piano");
    campoCapienza.setPromptText("Capienza");

    // Pulsanti
    btnInserisci = new Button("Inserisci");
    btnModifica = new Button("Modifica");
    btnCancella = new Button("Cancella");
    btnCerca = new Button("Cerca");

    // Tabella
    tabellaAule = new TableView<>();

    TableColumn<Aula, String> colCodice = new TableColumn<>("Codice");
    colCodice.setCellValueFactory(new PropertyValueFactory<>("codice"));

    TableColumn<Aula, String> colNome = new TableColumn<>("Nome");
    colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));

    TableColumn<Aula, String> colEdificio = new TableColumn<>("Edificio");
    colEdificio.setCellValueFactory(new PropertyValueFactory<>("edificio"));

    TableColumn<Aula, Integer> colPiano = new TableColumn<>("Piano");
    colPiano.setCellValueFactory(new PropertyValueFactory<>("piano"));

    TableColumn<Aula, Integer> colCapienza = new TableColumn<>("Capienza");
    colCapienza.setCellValueFactory(new PropertyValueFactory<>("capienza"));

    tabellaAule.getColumns().addAll(
            colCodice, colNome, colEdificio, colPiano, colCapienza
    );

    // Sezione inserimento
    GridPane griglia = new GridPane();
    griglia.setHgap(10);
    griglia.setVgap(10);

    griglia.add(new Label("Codice:"), 0, 0);
    griglia.add(campoCodice, 1, 0);

    griglia.add(new Label("Nome:"), 0, 1);
    griglia.add(campoNome, 1, 1);

    griglia.add(new Label("Edificio:"), 0, 2);
    griglia.add(campoEdificio, 1, 2);

    griglia.add(new Label("Piano:"), 2, 0);
    griglia.add(campoPiano, 3, 0);

    griglia.add(new Label("Capienza:"), 2, 1);
    griglia.add(campoCapienza, 3, 1);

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
            "Codice", "Nome", "Capienza"
    );
    criterioRicerca.setValue("Codice");

    HBox ricerca = new HBox(10);
    ricerca.getChildren().addAll(
            criterioRicerca, campoRicerca, btnCerca
    );

    // Composizione schermata
    root.getChildren().addAll(
            new Label("Gestione Aule"),
            griglia,
            pulsanti,
            ricerca,
            tabellaAule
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
     * @return Aula contenente i dati acquisiti.
     */

    public Aula leggiDatiAula() {

    String codice = campoCodice.getText().trim();
    String nome = campoNome.getText().trim();
    String edificio = campoEdificio.getText().trim();

    int piano;
    int capienza;

    try {
        piano = Integer.parseInt(campoPiano.getText().trim());
        capienza = Integer.parseInt(campoCapienza.getText().trim());
    } catch (NumberFormatException e) {
        throw new IllegalArgumentException(
                "Piano e capienza devono essere numeri interi."
        );
    }

    if (codice.isEmpty() || nome.isEmpty() || edificio.isEmpty()) {
        throw new IllegalArgumentException(
                "Compilare tutti i campi."
        );
    }

    return new Aula(codice, nome, edificio, piano, capienza);
}
    /**
     * @brief Restituisce l'aula selezionata nella tabella.
     * @return Aula selezionata oppure null.
     */
    public Aula getAulaSelezionata() {
        return tabellaAule.getSelectionModel().getSelectedItem();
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
     * @brief Aggiorna la tabella delle aule.
     * @param aule Lista delle aule da visualizzare.
     */
    public void aggiornaTabella(List<Aula> aule) {
        tabellaAule.setItems(
            FXCollections.observableArrayList(aule)
    );
    }

    /**
     * @brief Compila i campi con i dati di un'aula.
     * @param aula Aula da visualizzare nei campi.
     */
    public void compilaCampi(Aula aula) {
        if (aula == null) {
        return;
    }

    campoCodice.setText(aula.getCodice());
    campoNome.setText(aula.getNome());
    campoEdificio.setText(aula.getEdificio());
    campoPiano.setText(String.valueOf(aula.getPiano()));
    campoCapienza.setText(String.valueOf(aula.getCapienza()));
    }

    /**
     * @brief Svuota i campi di inserimento dei dati.
     */
    public void pulisciCampi() {
        campoCodice.clear();
    campoNome.clear();
    campoEdificio.clear();
    campoPiano.clear();
    campoCapienza.clear();
    campoRicerca.clear();

    tabellaAule.getSelectionModel().clearSelection();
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
    alert.setHeaderText("Cancellare l'aula selezionata?");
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
