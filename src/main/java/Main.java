/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */


import it.unisa.gruppo15.controller.MainController;
import it.unisa.gruppo15.persistence.GestioneFile;
import it.unisa.gruppo15.view.MainView;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        MainView view = new MainView();

        GestioneFile gestioneFile = new GestioneFile("archivio.dat");

        MainController controller = new MainController(view, gestioneFile);

        controller.inizializza();

        Scene scene = new Scene(view.getRoot(), 900, 600);

        stage.setTitle("Sistema di Prenotazione Aule");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

