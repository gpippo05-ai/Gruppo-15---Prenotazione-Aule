/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 *@brief  Rappresenta una prenotazione di un'aula.
 * 
 * Contiene i dati dell'attività, del docente,
 * dell'aula e dell'eventuale ricorrenza.
 */
public class Prenotazione implements Serializable{
    private UUID id;
    private Aula aula;
    private Docente docente;
    private String tipoAttivita;
    private String nomeAttivita;
    private LocalDateTime inizio;
    private LocalDateTime fine;
    private UUID idSerie;
    private LocalDate termineRicorrenza;
    
    /**
     * @brief Costruisce una prenotazione singola;
     * @param aula Aula prenotata.
     * @param docente Docente responsabile.
     * @param tipoAttivita Tipo di attivita.
     * @param nomeAttivita Denominazione dell'attivita.
     * @param inizio Data e ora di inizio.
     * @param fine Data e ora di fine.
     */
    public Prenotazione(Aula aula, Docente docente, String tipoAttivita, String nomeAttivita, LocalDateTime inizio, LocalDateTime fine){
        this.id = UUID.randomUUID();
        this.aula = aula;
        this.docente = docente;
        this.tipoAttivita = tipoAttivita;
        this.nomeAttivita = nomeAttivita;
        this.inizio = inizio;
        this.fine = fine;
        this.idSerie = null;
        this.termineRicorrenza = null;
    }
    
    /**
     * @brief Costruisce una prenotazione ricorrente.
     * @param aula Aula prenotata.
     * @param docente Docente responsabile.
     * @param tipoAttivita Tipo di attivita.
     * @param nomeAttivita Denominazione dell'attivita.
     * @param inizio Data e ora di inizio.
     * @param fine Data e ora di fine.
     * @param idSerie Identificativo della serie.
     * @param termineRicorrenza Data di fine della ricorrenza.
     */
    Prenotazione(Aula aula, Docente docente, String tipoAttivita, String nomeAttivita, LocalDateTime inizio, LocalDateTime fine, UUID idSerie, LocalDate termineRicorrenza){
        this(aula,docente,tipoAttivita,nomeAttivita,inizio,fine);
        this.idSerie = idSerie;
        this.termineRicorrenza = termineRicorrenza;
    }
    
    /**
     * @brief Restituisce l'identificativo della prenotazione.
     * @return Identificativo univoco.
     */
    public UUID getId(){
        return id;
    }
    
    /**
     * @brief Restituisce l'aula prenotata.
     * @return Aula associata.
     */
    public Aula getAula(){
        return aula;
    }
    
    /**
     * @brief Restituisce il docente responsabile.
     * @return Docente associato.
     */
    public Docente getDocente(){
        return docente;
    }
    
    /**
     * @brief Restituisce il tipo di attività.
     * @return Tipo di attività.
     */
    public String getTipoAttivita(){
        return tipoAttivita;
    }
    
    /**
     * @brief Restituisce il nome dell'attività.
     * @return Denominazione dell'attività.
     */
    public String getNomeAttivita(){
        return nomeAttivita;
    }
    
    /**
     * @brief Restituisce l'inizio della prenotazione.
     * @return Data e ora di inizio.
     */
    public LocalDateTime getInizio(){
        return inizio;
    }
    
    /**
     * @brief Restituisce la fine della prenotazione.
     * @return Data e ora di fine.
     */
    public LocalDateTime getFine(){
        return fine;
    }
    
    /**
     * @brief Restituisce l'identificativo della serie.
     * @return Identificativo della serie o null.
     */
    public UUID getIdSerie(){
        return idSerie;
    }
    
    /**
     * @brief Restituisce l termine della ricprrenza.
     * @return Data di termine o null.
     */
    public LocalDate getTermineRicorrenza(){
        return termineRicorrenza;
    }
    
    /**
     * @brief Verifica se la prenotazione è ricorrente.
     * @return true se appartien a una serie,
     *         false altrimen 
    */
    public boolean isRicorrente(){
        return idSerie != null;
    }
    
    /**
     * @brief Verifica la sovrapposizione temporale.
     * @param inizio Data e ora di inizio dell'intervallo.
     * @param fine Data e ora di fine dell'intervallo.
     * @return true se gli intervalli si sovrappongono,
     *         false altrimenti.
     */
    public boolean siSovrappone(LocalDateTime inizio, LocalDateTime fine){
        return this.inizio.isBefore(fine) && this.fine.isAfter(inizio);
    }
    
    
    
            
}
