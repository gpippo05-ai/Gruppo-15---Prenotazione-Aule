/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.model;

import java.io.Serializable;

/**
 *@brief Rappresentaun docente universitario.
 * 
 * Contiene i dati identificativi del docente.
 */
public class Docente implements Serializable{
    private String email;
    private String nome;
    private String cognome;
    
     /**
   * @brief Costruisce un oggetto Aula.
   * @param email E-mail istituzionale del docente.
   * @param nome Nome del docente.
   * @param cognome Cognome del docente.
   */
    public Docente(String email, String nome, String cognome) {
        
        this.email = email;
        this.nome = nome;
        this.cognome = cognome;
    }
    
    /**
     * @brief Restituisce l'email del docente.
     * @return E-mail istituzionale.
     */
    public String getEmail(){
        return email;
    }
    
    /**
     * @brief Restituisce il nome del docente.
     * @return Nome del docente.
     */
    public String getNome(){
        return nome;
    }
    
    /**
     * @brief Restituisce il cognome del docente.
     * @return Cognome del docente.
     */
    public String getCognome(){
        return cognome;
    }
    
    /**
     * @brief Modifica l'email del docente.
     * @param email Nuova email istituzionale.
     */
    void setEmail(String email){
        this.email = email;
    }
    
    /**
     * @brief Modifica il nome del docente.
     * @param nome Nuovo nome del docente.
     */
    void setNome(String nome){
        this.nome = nome;
    }
    
    /**
     * @brief Modifica il cognome del docente.
     * @param cognome Nuovo cognome del docente.
     */
    void setCognome(String cognome){
        this.cognome = cognome;
    }
    
}
