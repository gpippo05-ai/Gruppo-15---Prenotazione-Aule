/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

/**
 *@brief Rappresenta l'archivio dei dati del sistema.
 * 
 * Contiene le collezioni della aule, dei docenti 
 * e delle prenotazioni registrate.
 * 
 */
public class Archivio implements Serializable {
    private Map<String, Aula> aule;
    private Map<String, Docente> docenti;
    private List<Prenotazione> prenotazioni;
    
    /**
     * @brief Costruisce un archivio vuoto.
     */
    public Archivio(){
        aule = new HashMap<>();
        docenti = new HashMap<>();
        prenotazioni = new ArrayList<>();
    }
    
    /**
     * @brief Restituisce la mappa delle aule.
     * @return Mappa delle aule registrate.
     */
    public Map<String, Aula> getAule(){
        return aule;
    }
    
    /**
     * @brief Restituisce la mappa dei docenti.
     * @return Mappa dei docenti registrati.
     */
    public Map<String, Docente> getDocenti(){
        return docenti;
    }
    
    /**
     * @brief Restituisce la lista delle prenotazioni.
     * @return Lista delle prenotazioni registrate.
     */
    public List<Prenotazione> getPrenotazioni(){
        return prenotazioni;
    }
}
