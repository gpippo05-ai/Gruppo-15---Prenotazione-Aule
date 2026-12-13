/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.model;

import java.io.Serializable;

/**
 *@brief Rappresenta un'aula universitaria.
 * 
 * Contiene il codice identificativo, il nome, l'edificio,
 * il piano e la capienza dell'aula.
 */
public class Aula implements Serializable{
    private String codice;
    private String nome;
    private String edificio;
    private int piano;
    private int capienza;
    
   /**
   * @brief Costruisce un oggetto Aula.
   * @param codice Codice identificativo dell'aula.
   * @param nome Nome dell'aula.
   * @param edificio Edificio in cui si trova l'aula.
   * @param piano Piano dell'edificio.
   * @param capienza Numero massimo di posti.
   */
    public Aula(String codice, String nome, String edificio, int piano, int capienza) {
        
        this.codice = codice;
        this.nome = nome;
        this.edificio = edificio;
        this.piano = piano;
        this.capienza = capienza;
    }
    
    /**
    * @brief Restituisce il codice dell'aula.
    * @return Codice identificativo.
    */
    public String getCodice(){
        return codice;
    }
    
    /**
     * @brief Restituisce il nome dell'aula.
     * @return Nome dell'aula.
     */
    public String getNome(){
        return nome;
    }
    
     /**
     * @brief Restituisce il nome dell'edificio.
     * @return Nome dell'edificio.
     */
    public String getEdificio(){
        return edificio;
    }
    
    /**
     * @brief Restituisce il piano dell'aula.
     * @return Numero del piano.
     */
    public int getPiano(){
        return piano;
    }
    
    /**
     * @brief Restituisce la capienza dellaula.
     * @return Numero massimo di posti.
     */
    public int getCapienza(){
        return capienza;
    }
    
    /**
     * @brief Modifica il codice dell'aula.
     * @param codice Nuovo codice.
     */
    void setCodice(String codice){
        this.codice = codice;
    }
    
    /**
     * @brief Modifica il nome dell'aula.
     * @param nome Novo nome.
     */
    void setNome(String nome){
        this.nome = nome;
    }
    
    /**
     * @brief Modifica l'edificio dell'aula
     * @param edificio Nuovo edificio.
     */
    void setEdificio(String edificio){
        this.edificio = edificio;
    }
    
    /**
     * @brief Modifica il piano dell'aula.
     * @param piano Nuovo piano.
     */
    void setPiano(int piano){
        this.piano = piano;
    }
    
    /**
     * @brief Modifica la capienza dell'aula.
     * @param capienza Nuova capienza.
     */
    void setCapienza(int capienza){
        this.capienza = capienza;
    }
            
    
    
   
}
