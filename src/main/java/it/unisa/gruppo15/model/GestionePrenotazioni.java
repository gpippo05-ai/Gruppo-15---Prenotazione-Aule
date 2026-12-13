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
import java.util.ArrayList;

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
        if(p == null){
            throw new IllegalArgumentException("La prenotazione non puo essere null");
        }
        validaPrenotazione(p);
        
        if(verificaSovrapposizioneAula(p)){
            throw new IllegalArgumentException("L'aula è gia prenotata in questo intervallo");
        }
        if(verificaSovrapposizioneDocente(p)){
            throw new IllegalArgumentException("Il docente ha gia un 'altra prenotazione in questo intervallo");
        }
        archivio.getPrenotazioni().add(p);
    }
    
    /**
     * @brief Inserisce una serie di prenotazioni settimanali.
     * L'intera serie viene rifiutata in caso di conflitto.
     * @param prima Prima prenotazione della serie.
     * @param termine Data di termine della ricorrenza.
     */
    public void inserisciRicorrente(Prenotazione prima, LocalDate termine) {
        if(prima == null){
            throw new IllegalArgumentException("La prenotazione non puo essere null");
        }
        if(termine == null){
            throw new IllegalArgumentException("La data di termine non puo essere null");
        }
        validaPrenotazione(prima);

if (termine.isBefore(prima.getInizio().toLocalDate())) {
    throw new IllegalArgumentException(
        "La data di termine non puo precedere la data di inizio"
    );
}

List<Prenotazione> serie = generaSerie(prima,termine);
        for(Prenotazione p : serie){
            if(verificaSovrapposizioneAula(p)){
                throw new IllegalArgumentException("L'aula è¨ gia prenotata");
            }
             if(verificaSovrapposizioneDocente(p)){
                throw new IllegalArgumentException("Il docente ha gia una prenotazione");
            }
        }
        for(int i=0;i<serie.size();i++){
            for(int j=i+1;j<serie.size();j++){
                Prenotazione p1 = serie.get(i);
                Prenotazione p2 = serie.get(j);
                
                if(p1.getAula().equals(p2.getAula()) && p1.siSovrappone(p2.getInizio(), p2.getFine())){
                    throw new IllegalArgumentException("sovrapposizione tra prenotazioni della serie");
                }
                if(p1.getDocente().equals(p2.getDocente()) && p1.siSovrappone(p2.getInizio(), p2.getFine())){
                    throw new IllegalArgumentException("Il docente ha prenotazioni sovrapposte nella serie");
                }
            }
        }
        archivio.getPrenotazioni().addAll(serie);
    }

    /**
     * @brief Cancella una singola prenotazione.
     * @param id Identificativo della prenotazione.
     */
    public void cancellaPrenotazione(UUID id) {
        if(id == null){
            throw new IllegalArgumentException("L'id non puo essere null");
        }
            for(Prenotazione p : archivio.getPrenotazioni()){
                if(p.getId().equals(id)){
                    archivio.getPrenotazioni().remove(p);
                    return;
                }
            }
            
        throw new IllegalArgumentException("Prenotazione non trovata");    
        
    }

    /**
     * @brief Cancella le prenotazioni future di una serie.
     * @param idSerie Identificativo della serie ricorrente.
     * @return Numero di prenotazioni cancellate.
     */
    public int cancellaSerieFutura(UUID idSerie) {
        if(idSerie == null){
            throw new IllegalArgumentException("Id non puo essere null"); 
        }
        int cancellate = 0;
        LocalDateTime adessp = LocalDateTime.now();
        for(int i = archivio.getPrenotazioni().size()-1;i>=0;i--){
            Prenotazione p = archivio.getPrenotazioni().get(i);
            if(idSerie.equals(p.getIdSerie()) && !p.getInizio().isBefore(adessp)){
                archivio.getPrenotazioni().remove(i);
                cancellate++;
            }
        }
        return cancellate;
    }

    /**
     * @brief Restituisce tutte le prenotazioni.
     * @return Lista ordinata per data e ora di inizio.
     */
    public List<Prenotazione> getPrenotazioni() {
        List<Prenotazione> risultato  = new ArrayList<>(archivio.getPrenotazioni());
        for(int i=0;i<risultato.size();i++){
            for(int j=i+1;j<risultato.size();j++){
                Prenotazione p1=risultato.get(i);
                Prenotazione p2=risultato.get(j);
                
                if(p1.getInizio().isAfter(p2.getInizio())){
                    risultato.set(i, p2);
                    risultato.set(j, p1);
                }
            }
        }
        return risultato;
    }

    /**
     * @brief Filtra le prenotazioni per aula.
     * @param codice Codice dell'aula.
     * @return Lista delle prenotazioni dell'aula.
     */
    public List<Prenotazione> filtraPerAula(String codice) {
        List<Prenotazione> risultato = new ArrayList<>();
        for(Prenotazione prenotazione : getPrenotazioni()){
            if(prenotazione.getAula().getCodice().equals(codice)){
                risultato.add(prenotazione);
            }
        }
        return risultato;
    }

    /**
     * @brief Filtra le prenotazioni per docente.
     * @param email E-mail del docente.
     * @return Lista delle prenotazioni del docente.
     */
    public List<Prenotazione> filtraPerDocente(String email) {
        List<Prenotazione> risultato = new ArrayList<>();
        for(Prenotazione prenotazione : getPrenotazioni()){
            if(prenotazione.getDocente().getEmail().equalsIgnoreCase(email)){
                risultato.add(prenotazione);
            }
        }
        return risultato;
    }

    /**
     * @brief Ricerca le aule disponibili in un intervallo.
     * @param inizio Data e ora di inizio.
     * @param fine Data e ora di fine.
     * @return Lista delle aule disponibili.
     */
    public List<Aula> cercaAuleDisponibili(LocalDateTime inizio, LocalDateTime fine) {
        if (inizio == null || fine == null) {
    throw new IllegalArgumentException(
        "Inserire data e ora di inizio e fine"
    );
}

if (!fine.isAfter(inizio)) {
    throw new IllegalArgumentException(
        "La fine deve essere successiva all'inizio"
    );
}
        List<Aula> risultato = new ArrayList<>();
        for(Aula aula : archivio.getAule().values()){
           Prenotazione p = new Prenotazione(aula,null,"","",inizio,fine);
           if(!verificaSovrapposizioneAula(p)){
               risultato.add(aula);
           }
        }
        return risultato;
    }

    /**
     * @brief Verifica eventuali sovrapposizioni per l'aula.
     * @param p Prenotazione da controllare.
     * @return true se esiste una sovrapposizione.
     */
    private boolean verificaSovrapposizioneAula(Prenotazione p) {
        for(Prenotazione prenotazione : archivio.getPrenotazioni()){
            if(prenotazione.getAula().equals(p.getAula())){
                if(prenotazione.siSovrappone(p.getInizio(), p.getFine())){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * @brief Verifica eventuali sovrapposizioni per il docente.
     * @param p Prenotazione da controllare.
     * @return true se esiste una sovrapposizione.
     */
    private boolean verificaSovrapposizioneDocente(Prenotazione p) {
         for(Prenotazione prenotazione : archivio.getPrenotazioni()){
            if(prenotazione.getDocente().equals(p.getDocente())){
                if(prenotazione.siSovrappone(p.getInizio(), p.getFine())){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * @brief Genera le prenotazioni di unathrow new UnsupportedOperationException();
    } serie settimanale.
     * @param prima Prima prenotazione della serie.
     * @param termine Data di termine della ricorrenza.
     * @return Lista delle prenotazioni generate.
     */
    private List<Prenotazione> generaSerie(Prenotazione prima, LocalDate termine) {
        List<Prenotazione> serie = new ArrayList<>();
        UUID idSerie = UUID.randomUUID();
        LocalDateTime inizio = prima.getInizio();
        LocalDateTime fine   = prima.getFine();
        
        while(!inizio.toLocalDate().isAfter(termine)){
            Prenotazione p = new Prenotazione(
                    prima.getAula(),
                    prima.getDocente(),
                    prima.getTipoAttivita(),
                    prima.getNomeAttivita(),
                    inizio,
                    fine,
                    idSerie,
                    termine       
            );
            
            serie.add(p);
            
            inizio=inizio.plusWeeks(1);
            fine=fine.plusWeeks(1);
            
        }
        return serie;
    }

    /**
     * @brief Verifica la validitÃ  dei dati della prenotazione.
     * @param p Prenotazione da validare.
     */
    private void validaPrenotazione(Prenotazione p) {
        if(p.getAula() == null){
            throw new IllegalArgumentException("L'aula non puo essere null");
        }
        if(p.getDocente() == null){
            throw new IllegalArgumentException("Il docente non puo essere null");
        }
        if(p.getTipoAttivita() == null){
            throw new IllegalArgumentException("Il tipoattivita non puo essere null");
        }
        if(p.getNomeAttivita() == null){
            throw new IllegalArgumentException("Il nome non puo essere null");
        }
        if(p.getInizio() == null || p.getFine() == null){
            throw new IllegalArgumentException("fine o inizio non possono essere null");
        }
        if(!p.getFine().isAfter(p.getInizio())){
            throw new IllegalArgumentException("La fine deve essere successiva all'inizio");
        }
    }
}
