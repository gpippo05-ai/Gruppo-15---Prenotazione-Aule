/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.persistence;

import it.unisa.gruppo15.model.Archivio;

/**
 * @brief Gestisce la persistenza dei dati del sistema.
 *
 * Consente il salvataggio e il caricamento
 * dell'archivio mediante file.
 */
public class GestioneFile {

    private String nomeFile;

    /**
     * @brief Costruisce il gestore della persistenza.
     * @param nomeFile Percorso del file dell'archivio.
     */
    public GestioneFile(String nomeFile) {
        this.nomeFile = nomeFile;
    }

    /**
     * @brief Salva l'archivio su file.
     * @param archivio Archivio da salvare.
     */
    public void salva(Archivio archivio) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Carica l'archivio precedentemente salvato.
     * @return Archivio recuperato dal file.
     */
    public Archivio carica() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Verifica l'esistenza del file dell'archivio.
     * @return true se il file esiste, false altrimenti.
     */
    public boolean esisteFile() {
        throw new UnsupportedOperationException();
    }
}
