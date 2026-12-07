/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.controller;

import it.unisa.gruppo15.model.GestioneDocenti;
import it.unisa.gruppo15.view.DocentiView;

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
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Aggiorna i dati visualizzati nella View.
     */
    public void aggiornaVista() {
        throw new UnsupportedOperationException();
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
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Gestisce la modifica di un docente.
     */
    private void gestisciModifica() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Gestisce la cancellazione di un docente.
     */
    private void gestisciCancellazione() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Gestisce la ricerca dei docenti.
     */
    private void gestisciRicerca() {
        throw new UnsupportedOperationException();
    }
}
