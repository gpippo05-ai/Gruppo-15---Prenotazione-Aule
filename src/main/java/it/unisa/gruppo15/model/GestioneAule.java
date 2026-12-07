/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.model;

import java.io.Serializable;
import java.util.List;
/**
 *@brief Gestisce le operazioni relative alle aule.
 * 
 * Consente l'inserimento, la modifica, la ricerca
 * e la cancellazione delle aule presenti nell'archivio.
 */
public class GestioneAule implements Serializable{
    private Archivio archivio;
    
    /**
     * @brief Costruisce il gestore della aule.
     * @param archivio Archivio condiviso.
     */
    public GestioneAule(Archivio archivio){
        this.archivio = archivio;
    }
    
    /**
     * @brief Inserisce una nuova aula nell'archivio.
     * @param aula Aula da inserire.
     */
    public void inserisciAula(Aula aula){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Modifica i dati di un'aula nell'archivio.
     * @param codice Codice attuale dell'aula.
     * @param nuoviDati Nuovi dati dell'aula.
     */
    public void modificaAula(String codice, Aula nuoviDati){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Cancella un'aula priva di prenotazioni.
     * @param codice Codice dell'aula da cancellare.
     */
    public void cancellaAula(String codice){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Restituisce tutte le aule registrate.
     * @return Lista delle aule.
     */
    public List<Aula> getAule(){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Ricerca un'aula tramite il codice.
     * @param codice Codice da ricercare.
     * @return Aula trovata oppure null.
     */
    public Aula cercaPerCodice(String codice){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Ricerca le aule tramite il nome.
     * @param nome Nome da ricercare.
     * @return Lista delle aule corrispondenti.
     */
    public List<Aula> cercaPerNome(String nome){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Ricerca le aule per capienza minima.
     * @param capienzaMinima Numero minimo di posti.
     * @return Lista delle aule che soddisfano il criterio
     */
    public List<Aula> cercaPerCapienza(int capienzaMinima){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Verifica se un codice è gia presente.
     * @param codice Codice da verificare.
     * @return true se il codice esiste,
     *         false altrimenti.
     */
    public boolean esisteCodice(String codice){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Verifica se un'aula ha prenotazioni associate.
     * @param aula Aula da controllare.
     * @return true se esistono prenotazioni associate,
     *         false altrimenti.
     */
    public boolean haPrenotazioni(Aula aula){
        throw new UnsupportedOperationException();
    }
    
}
