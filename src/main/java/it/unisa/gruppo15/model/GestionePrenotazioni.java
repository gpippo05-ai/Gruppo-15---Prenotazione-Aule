/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.gruppo15.model;

import java.util.List;
import java.util.UUID;
import java.time.LocalDate;
import java.time.LocalDateTime;

 /**
 * @brief Gestisce le operazioni relative alle prenotazioni.
 *
 * Consente l'inserimento, la cancellazione, la consultazione
 * delle prenotazioni e la ricerca delle aule disponibili.
 * Gestisce inoltre le ricorrenze e le sovrapposizioni.
 */
public class GestionePrenotazioni {

    private Archivio archivio;

    /**
     * @brief Costruisce il gestore delle prenotazioni.
     * @param archivio Archivio condiviso del sistema.
     */
    public GestionePrenotazioni(Archivio archivio) {
        this.archivio = archivio;
    }

    /**
     * @brief Inserisce una prenotazione singola.
     * @param p Prenotazione da inserire.
     */
    public void inserisciPrenotazione(Prenotazione p) {
        throw new UnsupportedOperationException();
    }
    
    /**
     * @brief Inserisce una serie di prenotazioni settimanali.
     * L'intera serie viene rifiutata in caso di conflitto.
     * @param prima Prima prenotazione della serie.
     * @param termine Data di termine della ricorrenza.
     */
    public void inserisciRicorrente(Prenotazione prima,
                                   LocalDate termine) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Cancella una singola prenotazione.
     * @param id Identificativo della prenotazione.
     */
    public void cancellaPrenotazione(UUID id) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Cancella le prenotazioni future di una serie.
     * @param idSerie Identificativo della serie ricorrente.
     * @return Numero di prenotazioni cancellate.
     */
    public int cancellaSerieFutura(UUID idSerie) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Restituisce tutte le prenotazioni.
     * @return Lista ordinata per data e ora di inizio.
     */
    public List<Prenotazione> getPrenotazioni() {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Filtra le prenotazioni per aula.
     * @param codice Codice dell'aula.
     * @return Lista delle prenotazioni dell'aula.
     */
    public List<Prenotazione> filtraPerAula(String codice) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Filtra le prenotazioni per docente.
     * @param email E-mail del docente.
     * @return Lista delle prenotazioni del docente.
     */
    public List<Prenotazione> filtraPerDocente(String email) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Ricerca le aule disponibili in un intervallo.
     * @param inizio Data e ora di inizio.
     * @param fine Data e ora di fine.
     * @return Lista delle aule disponibili.
     */
    public List<Aula> cercaAuleDisponibili(LocalDateTime inizio, LocalDateTime fine) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Verifica eventuali sovrapposizioni per l'aula.
     * @param p Prenotazione da controllare.
     * @return true se esiste una sovrapposizione.
     */
    private boolean verificaSovrapposizioneAula(Prenotazione p) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Verifica eventuali sovrapposizioni per il docente.
     * @param p Prenotazione da controllare.
     * @return true se esiste una sovrapposizione.
     */
    private boolean verificaSovrapposizioneDocente(Prenotazione p) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Genera le prenotazioni di una serie settimanale.
     * @param prima Prima prenotazione della serie.
     * @param termine Data di termine della ricorrenza.
     * @return Lista delle prenotazioni generate.
     */
    private List<Prenotazione> generaSerie(Prenotazione prima, LocalDate termine) {
        throw new UnsupportedOperationException();
    }

    /**
     * @brief Verifica la validità dei dati della prenotazione.
     * @param p Prenotazione da validare.
     */
    private void validaPrenotazione(Prenotazione p) {
        throw new UnsupportedOperationException();
    }
}
