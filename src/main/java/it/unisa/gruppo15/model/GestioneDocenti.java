/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.model;

import java.util.ArrayList;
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
        if(docente == null){
            throw new IllegalArgumentException("Docente non puo essere null");
        }
        String email = docente.getEmail();
        if(email == null){
            throw new IllegalArgumentException("L'email non è valida");
        }
        if(esisteEmail(email)){
            throw new IllegalArgumentException("L'email esiste gia");
        }
        archivio.getDocenti().put(email, docente);
        
    }
    
    /**
     * @brief Modifica i dati di un docente nell'archivio.
     * @param email E-mail attuale del docente.
     * @param nuoviDati Nuovi dati del docente.
     */
    public void modificaDocente(String email, Docente nuoviDati){
        if(!esisteEmail(email)){
            throw new IllegalArgumentException("Docente non trovato");
        }
         if (nuoviDati == null) {
        throw new IllegalArgumentException("I nuovi dati non possono essere null");
    }
         

        String nuovaEmail = nuoviDati.getEmail();
        
        if(nuovaEmail == null){
            throw new IllegalArgumentException("Email non valida");
        }
        if (!email.equals(nuovaEmail) && esisteEmail(nuovaEmail)) {
    throw new IllegalArgumentException(
        "L'email è gia esistente"
    );
}
        
        Docente docente = archivio.getDocenti().get(email);
        archivio.getDocenti().remove(email);
        docente.setEmail(nuovaEmail);
        docente.setNome(nuoviDati.getNome());
        docente.setCognome(nuoviDati.getCognome());

        archivio.getDocenti().put(nuovaEmail, docente);


    }
    
    /**
     * @brief Cancella i dati di un docente privo di prenotazioni.
     * @param email E-mail del docente da cancellare.
     */
    public void cancellaDocente(String email){
        if(!esisteEmail(email)){
            throw new IllegalArgumentException("Docente non trovato");
        }
        Docente docente = archivio.getDocenti().get(email);
        if(!haPrenotazioni(docente)){
            archivio.getDocenti().remove(email);
        }
    }
    
    /**
     * @brief Restituisce tutti i docenti registrati.
     * @return Lista dei docenti ordinata per cognome e nome.
     */
    public List<Docente> getDocenti(){
        List<Docente> risultato = new ArrayList<>(archivio.getDocenti().values());

    for (int i = 0; i < risultato.size(); i++) {
        for (int j = i + 1; j < risultato.size(); j++) {

            Docente d1 = risultato.get(i);
            Docente d2 = risultato.get(j);

            int confronto = d1.getCognome().compareToIgnoreCase(d2.getCognome());

            if (confronto > 0 || (confronto == 0 && d1.getNome().compareToIgnoreCase(d2.getNome()) > 0)) {

                risultato.set(i, d2);
                risultato.set(j, d1);
            }
        }
    }

    return risultato;
    }
    
    /**
     * @brief Ricerca un docente tramite e-mail;
     * @param email E-mail del docente da ricercare.
     * @return Docente trovato oppure null.
     */
    public Docente cercaPerEmail(String email){
        if(!esisteEmail(email)){
            return null;
        }
        return archivio.getDocenti().get(email);
        
            
    }
    
    /**
     * @brief Ricerca i docenti tramite cognoome.
     * @param cognome Cognome da ricercare.
     * @return Lista dei docenti corrispondenti.
     */
    public List<Docente> cercaPerCognome(String cognome){
       List<Docente> risultato = new ArrayList<>();
       for(Docente docente : archivio.getDocenti().values()){
           if(docente.getCognome().equalsIgnoreCase(cognome)){
               risultato.add(docente);
           }
       }
       return risultato;
    }
    
    /**
     * @brief Verifica se un'email è gia presente.
     * @param email E-mail da ricercare.
     * @return true se presente,
     *         false altrimenti.
     */
    public boolean esisteEmail(String email){
        return archivio.getDocenti().containsKey(email);
    }
    
    /**
     * @brief Verifica se un docente ha prenotazioni associate.
     * @param docente Docente da controllare.
     * @return true se esistono prenotazioni associate,
     *         false altrimenti.
     */
    public boolean haPrenotazioni(Docente docente){
        for(Prenotazione prenotazione : archivio.getPrenotazioni()){
            if(prenotazione.getDocente().equals(docente))
                return true;
        }
        return false;
    }
    
 }
