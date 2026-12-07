/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.model;

import java.util.List;

/**
 *@brief Gestisce le operazioni relative ai docenti.
 * 
 * Consente l'inserimento, la modifica, la ricerca
 * e la cancellazione dei docenti presenti nell'archivio.
 */
public class GestioneDocenti {
    private Archivio archivio;
    
    /**
     * @brief Costruisce il gestore dei docenti.
     * @param archivio Archivio condiviso.
     */
    public GestioneDocenti(Archivio archivio){
        this.archivio = archivio;
    }
    
    /**
     * @brief Inserisce un nuovo docente nell'archivio.
     * @param docente Docente da inserire.
     */
    public void inserisciDocente(Docente docente){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Modifica i dati di un docente nell'archivio.
     * @param email E-mail attuale del docente.
     * @param nuoviDati Nuovi dati del docente.
     */
    public void modificaDocente(String email, Docente nuoviDati){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Cancella i dati di un docente privo di prenotazioni.
     * @param email E-mail del docente da cancellare.
     */
    public void modificaAula(String email){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Restituisce tutti i docenti registrati.
     * @return Lista dei docenti ordinata per cognome e nome.
     */
    public List<Docente> getDocenti(){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Ricerca un docente tramite e-mail;
     * @param email E-mail del docente da ricercare.
     * @return Docente trovato oppure null.
     */
    public Docente cercaPerEmail(String email){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Ricerca i docenti tramite cognoome.
     * @param cognome Cognome da ricercare.
     * @return Lista dei docenti corrispondenti.
     */
    public List<Docente> cercaPerCognome(String cognome){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Verifica se un'email è gia presente.
     * @param email E-mail da ricercare.
     * @return true se presente,
     *         false altrimenti.
     */
    public boolean esisteEmail(String email){
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Verifica se un docente ha prenotazioni associate.
     * @param docente Docente da controllare.
     * @return true se esistono prenotazioni associate,
     *         false altrimenti.
     */
    public boolean haPrenotazioni(Docente docente){
        throw new UnsupportedOperationException();
    }
}
