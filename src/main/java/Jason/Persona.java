package Jason;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Persona {
    private Long id;
    private String nome;
    private String cognome;
    private String email;
    private LocalDate dataNascita;
    private char sesso; // 'M' o 'F'
    private List<Partecipazione> listaPartecipazioni = new ArrayList<>();

    public Persona() {}

    public Persona(Long id, String nome, String cognome, String email, LocalDate dataNascita, char sesso) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.dataNascita = dataNascita;
        this.sesso = sesso;
    }

    // Getter e Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCognome() { return cognome; }
    public void setCognome(String cognome) { this.cognome = cognome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public LocalDate getDataNascita() { return dataNascita; }
    public void setDataNascita(LocalDate dataNascita) { this.dataNascita = dataNascita; }
    public char getSesso() { return sesso; }
    public void setSesso(char sesso) { this.sesso = sesso; }
    public List<Partecipazione> getListaPartecipazioni() { return listaPartecipazioni; }
    public void setListaPartecipazioni(List<Partecipazione> listaPartecipazioni) { this.listaPartecipazioni = listaPartecipazioni; }
}

