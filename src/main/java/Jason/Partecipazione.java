package Jason;

public class Partecipazione {
    public enum Stato { CONFERMATA, DA_CONFERMARE }

    private Long id;
    private Persona persona;
    private Evento evento;
    private Stato stato;

    public Partecipazione() {}

    public Partecipazione(Long id, Persona persona, Evento evento, Stato stato) {
        this.id = id;
        this.persona = persona;
        this.evento = evento;
        this.stato = stato;
    }

    // Getter e Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Persona getPersona() { return persona; }
    public void setPersona(Persona persona) { this.persona = persona; }
    public Evento getEvento() { return evento; }
    public void setEvento(Evento evento) { this.evento = evento; }
    public Stato getStato() { return stato; }
    public void setStato(Stato stato) { this.stato = stato; }
}

