/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.controller;

import it.unisa.gruppo15.model.GestioneAule;
import it.unisa.gruppo15.view.AuleView;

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
     * @return Interfaccia grafica delle aule.
     */
    public AuleView getView() {
        return view;
    }

    /**
     * @brief Gestisce l'inserimento di una nuova aula.
     */
    private void gestisciInserimento() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Gestisce la modifica di un'aula.
     */
    private void gestisciModifica() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Gestisce la cancellazione di un'aula.
     */
    private void gestisciCancellazione() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Gestisce la ricerca delle aule.
     */
    private void gestisciRicerca() {
        throw new UnsupportedOperationException();
    }
}
