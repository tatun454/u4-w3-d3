package Jason;

import java.util.ArrayList;
import java.util.List;

public class PersonaDAO {
    private List<Persona> persone = new ArrayList<>();

    public void save(Persona persona) {
        persone.add(persona);
    }

    public List<Persona> findAll() {
        return persone;
    }
}

