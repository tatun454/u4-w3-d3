package Jason;

import java.util.ArrayList;
import java.util.List;

public class EventoDAO {
    private List<Evento> eventi = new ArrayList<>();

    public void save(Evento evento) {
        eventi.add(evento);
    }

    public List<Evento> findAll() {
        return eventi;
    }
}

