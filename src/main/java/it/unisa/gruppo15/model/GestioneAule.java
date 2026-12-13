/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.model;

import java.io.Serializable;
import java.util.ArrayList;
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
        if(aula == null){
            throw new IllegalArgumentException("L'aula è null");
        }
        String codice = aula.getCodice();
        if(codice == null){
            throw new IllegalArgumentException("Il codice non uò essere nullo");
        }
        
        if(esisteCodice(codice)){
            throw new IllegalArgumentException("Esiste gia un aula con questo codice");
        }
        if (aula.getCapienza() <= 0) {
            throw new IllegalArgumentException("La capienza deve essere maggiore di zero" );
        }
        archivio.getAule().put(codice, aula);
    }
    
    /**
     * @brief Modifica i dati di un'aula nell'archivio.
     * @param codice Codice attuale dell'aula.
     * @param nuoviDati Nuovi dati dell'aula.
     */
    public void modificaAula(String codice, Aula nuoviDati){
        if(!esisteCodice(codice)){
            throw new IllegalArgumentException("L'aula non è stata trovata");
        }
        if(nuoviDati == null){
            throw new IllegalArgumentException("I nuovidati non possono essere null");
        }
        String nuovoCodice = nuoviDati.getCodice();
        if(nuovoCodice == null){
           throw new IllegalArgumentException("Il codice non può essere vuoto");
        }
       
        if (!codice.equals(nuovoCodice) && esisteCodice(nuovoCodice)) {
    throw new IllegalArgumentException(
        "Il nuovo codice è gia usato"
    );
}
        if (nuoviDati.getCapienza() <= 0) {
    throw new IllegalArgumentException(
        "La capienza deve essere maggiore di zero"
    );
}
        Aula aula = archivio.getAule().get(codice);
        
        archivio.getAule().remove(codice);
        aula.setCodice(nuovoCodice);
        aula.setNome(nuoviDati.getNome());
        aula.setCapienza(nuoviDati.getCapienza());
        aula.setEdificio(nuoviDati.getEdificio());
        aula.setPiano(nuoviDati.getPiano());
        
        archivio.getAule().put(nuovoCodice, aula);
    }
    
    /**
     * @brief Cancella un'aula priva di prenotazioni.
     * @param codice Codice dell'aula da cancellare.
     */
    public void cancellaAula(String codice){
        if(!esisteCodice(codice)){
            throw new IllegalArgumentException("Aula non trovata");
        }
        Aula aula = archivio.getAule().get(codice);
        
        if(!haPrenotazioni(aula)){
            archivio.getAule().remove(codice);
        }
    }
    
    /**
     * @brief Restituisce tutte le aule registrate.
     * @return Lista delle aule.
     */
    public List<Aula> getAule(){
        return new ArrayList<>(archivio.getAule().values());
    }
    
    /**
     * @brief Ricerca un'aula tramite il codice.
     * @param codice Codice da ricercare.
     * @return Aula trovata oppure null.
     */
    public Aula cercaPerCodice(String codice){
        if(!esisteCodice(codice)){
           return null;
        }
        return archivio.getAule().get(codice);
    }
    
    /**
     * @brief Ricerca le aule tramite il nome.
     * @param nome Nome da ricercare.
     * @return Lista delle aule corrispondenti.
     */
    public List<Aula> cercaPerNome(String nome){
        List<Aula> risultato  = new ArrayList<>();
        for(Aula aula : archivio.getAule().values()){
            if(aula.getNome().equalsIgnoreCase(nome)){
                risultato.add(aula);
            }
        }
        return risultato;
    }
    
    /**
     * @brief Ricerca le aule per capienza minima.
     * @param capienzaMinima Numero minimo di posti.
     * @return Lista delle aule che soddisfano il criterio
     */
    public List<Aula> cercaPerCapienza(int capienzaMinima){
        List<Aula> risultato  = new ArrayList<>();
        for(Aula aula : archivio.getAule().values()){
            if(aula.getCapienza() >= capienzaMinima){
                risultato.add(aula);
            }
        }
        return risultato;
    }
    
    /**
     * @brief Verifica se un codice è gia presente.
     * @param codice Codice da verificare.
     * @return true se il codice esiste,
     *         false altrimenti.
     */
    public boolean esisteCodice(String codice){
        return archivio.getAule().containsKey(codice);
    }
    
    /**
     * @brief Verifica se un'aula ha prenotazioni associate.
     * @param aula Aula da controllare.
     * @return true se esistono prenotazioni associate,
     *         false altrimenti.
     */
    public boolean haPrenotazioni(Aula aula){
        for(Prenotazione prenotazione : archivio.getPrenotazioni()){
            if(prenotazione.getAula().equals(aula))
                return true;
        }
        return false;
    }
    
}
