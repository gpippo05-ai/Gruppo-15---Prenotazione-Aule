/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.view;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.control.Alert;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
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
        root = new BorderPane();
        
        btnAule = new Button("Gestione Aule");
        btnDocenti = new Button("Gestione Docenti");
        btnPrenotazioni = new Button("Gestione Prenotazioni");
        btnAule.setStyle(
           "-fx-background-color: #1976D2; -fx-text-fill: white; -fx-font-weight: bold;"
        );

        btnDocenti.setStyle(
           "-fx-background-color: #1976D2; -fx-text-fill: white; -fx-font-weight: bold;"
        );

        btnPrenotazioni.setStyle(
           "-fx-background-color: #1976D2; -fx-text-fill: white; -fx-font-weight: bold;"
        );

        HBox menu = new HBox(20);

       menu.getChildren().addAll(
          btnAule,
          btnDocenti,
          btnPrenotazioni
        );
       
       menu.setAlignment(Pos.CENTER);
       menu.setPadding(new Insets(20));

        root.setTop(menu);
        
        Label titolo = new Label("Benvenuto nel sistema!");
        titolo.setStyle(
          "-fx-font-size: 28px;" +
          "-fx-font-weight: bold;" +
          "-fx-text-fill: #1976D2;"
        );

        Label sottotitolo = new Label("Sistema di Prenotazione Aule");
        sottotitolo.setStyle("-fx-font-size: 18px;");
 
        Label istruzione = new Label("Seleziona una sezione per iniziare.");
        istruzione.setStyle("-fx-font-size: 15px;");

        VBox contenuto = new VBox(15);
        contenuto.getChildren().addAll(titolo, sottotitolo, istruzione);
        contenuto.setAlignment(Pos.CENTER);

        root.setCenter(contenuto);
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
        root.setCenter(contenuto);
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
        Alert alert = new Alert(Alert.AlertType.ERROR);

        alert.setTitle("Errore");
        alert.setHeaderText("Si è verificato un errore");
        alert.setContentText(messaggio);

        alert.showAndWait();
    }
}