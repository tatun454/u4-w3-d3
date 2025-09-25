package Jason;

import java.util.ArrayList;
import java.util.List;

public class Evento {
    private Long id;
    private String nome;
    private Location location;
    private List<Partecipazione> partecipazioni = new ArrayList<>();

    public Evento() {}

    public Evento(Long id, String nome, Location location) {
        this.id = id;
        this.nome = nome;
        this.location = location;
    }

    // Getter e Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public Location getLocation() { return location; }
    public void setLocation(Location location) { this.location = location; }
    public List<Partecipazione> getPartecipazioni() { return partecipazioni; }
    public void setPartecipazioni(List<Partecipazione> partecipazioni) { this.partecipazioni = partecipazioni; }
}
