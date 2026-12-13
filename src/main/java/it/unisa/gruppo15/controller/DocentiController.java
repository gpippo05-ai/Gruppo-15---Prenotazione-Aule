/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.controller;

import it.unisa.gruppo15.model.GestioneDocenti;
import it.unisa.gruppo15.view.DocentiView;
import it.unisa.gruppo15.model.Docente;
import java.util.ArrayList;
import java.util.List;

/**
 * @brief Controller della gestione dei docenti.
 *
 * Coordina le interazioni tra DocentiView e GestioneDocenti,
 * gestendo le operazioni richieste dall'operatore.
 */
public class DocentiController {

    private DocentiView view;
    private GestioneDocenti gestioneDocenti;
    private Runnable azioneSalvataggio;

    /**
     * @brief Costruisce il controller dei docenti.
     * @param view Interfaccia grafica dei docenti.
     * @param gestioneDocenti Gestore dei docenti.
     * @param azioneSalvataggio Azione di salvataggio.
     */
    public DocentiController(DocentiView view,
                            GestioneDocenti gestioneDocenti,
                            Runnable azioneSalvataggio) {

        this.view = view;
        this.gestioneDocenti = gestioneDocenti;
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
        view.aggiornaTabella(gestioneDocenti.getDocenti());
    }

    /**
     * @brief Restituisce la View associata.
     * @return Interfaccia grafica dei docenti.
     */
    public DocentiView getView() {
        return view;
    }

    /**
     * @brief Gestisce l'inserimento di un nuovo docente.
     */
    private void gestisciInserimento() {
        try {
            Docente docente = view.leggiDatiDocente();

            gestioneDocenti.inserisciDocente(docente);

            azioneSalvataggio.run();
            aggiornaVista();
            view.pulisciCampi();

            view.mostraMessaggio("Docente inserito correttamente.");

        } catch (IllegalArgumentException e) {
            view.mostraErrore(e.getMessage());
        }
    }

    /**
     * @brief Gestisce la modifica di un docente.
     */
     private void gestisciModifica() {
        Docente selezionato = view.getDocenteSelezionato();

        if (selezionato == null) {
            view.mostraErrore("Seleziona un docente da modificare.");
            return;
        }

        try {
            Docente nuoviDati = view.leggiDatiDocente();

            gestioneDocenti.modificaDocente(selezionato.getEmail(), nuoviDati);

            azioneSalvataggio.run();
            aggiornaVista();
            view.pulisciCampi();

            view.mostraMessaggio("Docente modificato correttamente.");

        } catch (IllegalArgumentException e) {
            view.mostraErrore(e.getMessage());
        }
    }

    /**
     * @brief Gestisce la cancellazione di un docente.
     */
     private void gestisciCancellazione() {
        Docente selezionato = view.getDocenteSelezionato();

        if (selezionato == null) {
            view.mostraErrore("Seleziona un docente da cancellare.");
            return;
        }

        if (!view.confermaCancellazione()) {
            return;
        }

        try {
            if (gestioneDocenti.haPrenotazioni(selezionato)) {
    view.mostraErrore("Impossibile cancellare un docente con prenotazioni associate.");
    return;
}
            gestioneDocenti.cancellaDocente(selezionato.getEmail());

            azioneSalvataggio.run();
            aggiornaVista();
            view.pulisciCampi();

            view.mostraMessaggio("Docente cancellato correttamente.");

        } catch (IllegalArgumentException e) {
            view.mostraErrore(e.getMessage());
        }
    }

    /**
     * @brief Gestisce la ricerca dei docenti.
     */
    private void gestisciRicerca() {
        String criterio = view.getCriterioRicerca();
        String testo = view.getTestoRicerca();

        if (testo == null || testo.trim().isEmpty()) {
            aggiornaVista();
            return;
        }

        if (criterio.equals("Email")) {
            Docente docente = gestioneDocenti.cercaPerEmail(testo.trim());

            List<Docente> risultato = new ArrayList<>();

            if (docente != null) {
                risultato.add(docente);
            }

            view.aggiornaTabella(risultato);

        } else if (criterio.equals("Cognome")) {
            List<Docente> risultato = gestioneDocenti.cercaPerCognome(testo.trim());

            view.aggiornaTabella(risultato);
        }
    }
}
