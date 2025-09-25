package Jason;

public class Location {
    private Long id;
    private String nome;
    private String citta;

    public Location() {}

    public Location(Long id, String nome, String citta) {
        this.id = id;
        this.nome = nome;
        this.citta = citta;
    }

    // Getter e Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCitta() { return citta; }
    public void setCitta(String citta) { this.citta = citta; }
}

