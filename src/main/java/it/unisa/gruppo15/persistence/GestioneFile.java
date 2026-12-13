/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.persistence;

import it.unisa.gruppo15.model.Archivio;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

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
        if(archivio == null){
            throw new IllegalArgumentException("L'archivio non puo essere null");
        }
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(nomeFile))){
            out.writeObject(archivio);
        } catch(IOException e){
            throw new RuntimeException("Errore durante il salvataggio",e);
        }
    }

    /**
     * @brief Carica l'archivio precedentemente salvato.
     * @return Archivio recuperato dal file.
     */
    public Archivio carica() throws ClassNotFoundException{
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(nomeFile))){
            Archivio archivio = (Archivio) in.readObject();
            return archivio;
        } catch(IOException e){
            throw new RuntimeException("Errore durante il caricamento",e);
        }
    }

    /**
     * @brief Verifica l'esistenza del file dell'archivio.
     * @return true se il file esiste, false altrimenti.
     */
    public boolean esisteFile() {
        File file = new File(nomeFile);
        return file.exists();
}
}
