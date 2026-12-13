/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.controller;

import it.unisa.gruppo15.model.GestioneAule;
import it.unisa.gruppo15.view.AuleView;
import it.unisa.gruppo15.model.Aula;
import java.util.List;

/**
 * @brief Controller della gestione delle aule.
 *
 * Coordina le interazioni tra AuleView e GestioneAule,
 * gestendo le operazioni richieste dall'operatore.
 */
public class AuleController {

    private AuleView view;
    private GestioneAule gestioneAule;
    private Runnable azioneSalvataggio;

    /**
     * @brief Costruisce il controller delle aule.
     * @param view Interfaccia grafica delle aule.
     * @param gestioneAule Gestore delle aule.
     * @param azioneSalvataggio Azione di salvataggio.
     */
    public AuleController(AuleView view,
                          GestioneAule gestioneAule,
                          Runnable azioneSalvataggio) {

        this.view = view;
        this.gestioneAule = gestioneAule;
        this.azioneSalvataggio = azioneSalvataggio;
    }

    /**
     * @brief Configura la gestione degli eventi della View.
     */
    public void inizializza() {
         view.getBtnInserisci().setOnAction(e -> gestisciInserimento());

    view.getBtnModifica().setOnAction(e -> gestisciModifica());

    view.getBtnCancella().setOnAction(e -> gestisciCancellazione());

    view.getBtnCerca().setOnAction(e -> gestisciRicerca());

    aggiornaVista();
    }

    /**
     * @brief Aggiorna i dati visualizzati nella View.
     */
    public void aggiornaVista() {
        view.aggiornaTabella(gestioneAule.getAule());
    }

    /**
     * @brief Restituisce la View associata.
     * @return Interfaccia grafica delle aule.
     */
    public AuleView getView() {
        return view;
    }

    /**
     * @brief Gestisce l'inserimento di una nuova aula.
     */
    private void gestisciInserimento() {
        try {
        Aula aula = view.leggiDatiAula();

        gestioneAule.inserisciAula(aula);

        azioneSalvataggio.run();

        aggiornaVista();
        view.pulisciCampi();

        view.mostraMessaggio("Aula inserita correttamente.");

    } catch (IllegalArgumentException e) {
        view.mostraErrore(e.getMessage());
    }
    }

    /**
     * @brief Gestisce la modifica di un'aula.
     */
    private void gestisciModifica() {

    Aula selezionata = view.getAulaSelezionata();

    if (selezionata == null) {
        view.mostraErrore("Selezionare un'aula dalla tabella.");
        return;
    }

    try {
        Aula nuoviDati = view.leggiDatiAula();

        gestioneAule.modificaAula(
                selezionata.getCodice(),
                nuoviDati
        );

        azioneSalvataggio.run();

        aggiornaVista();
        view.pulisciCampi();

        view.mostraMessaggio("Aula modificata correttamente.");

    } catch (IllegalArgumentException e) {
        view.mostraErrore(e.getMessage());
    }
}

    /**
     * @brief Gestisce la cancellazione di un'aula.
     */
    private void gestisciCancellazione() {

    Aula selezionata = view.getAulaSelezionata();

    if (selezionata == null) {
        view.mostraErrore("Selezionare un'aula dalla tabella.");
        return;
    }

    if (!view.confermaCancellazione()) {
        return;
    }

    try {
        if(gestioneAule.haPrenotazioni(selezionata)) {
        view.mostraErrore("Impossibile cancellare un'aula con prenotazioni associate.");
        return;
}
        gestioneAule.cancellaAula(selezionata.getCodice());

        azioneSalvataggio.run();

        aggiornaVista();
        view.pulisciCampi();

        view.mostraMessaggio("Aula cancellata correttamente.");

    } catch (IllegalArgumentException e) {
        view.mostraErrore(e.getMessage());
    }
}

    /**
     * @brief Gestisce la ricerca delle aule.
     */
    private void gestisciRicerca() {

    String criterio = view.getCriterioRicerca();
    String testo = view.getTestoRicerca();

    try {

        if (testo.isEmpty()) {
            aggiornaVista();
            return;
        }

        if (criterio.equals("Codice")) {

            Aula aula = gestioneAule.cercaPerCodice(testo);

            List<Aula> risultato = new java.util.ArrayList<>();

            if (aula != null) {
                risultato.add(aula);
            }

            view.aggiornaTabella(risultato);

        } else if (criterio.equals("Nome")) {

            List<Aula> risultato =
                    gestioneAule.cercaPerNome(testo);

            view.aggiornaTabella(risultato);

        } else if (criterio.equals("Capienza")) {

            int capienza = Integer.parseInt(testo);

            List<Aula> risultato =
                    gestioneAule.cercaPerCapienza(capienza);

            view.aggiornaTabella(risultato);
        }

    } catch (NumberFormatException e) {
        view.mostraErrore("La capienza deve essere un numero intero.");
    }
}
}
