package Jason;

import java.util.ArrayList;
import java.util.List;

public class PartecipazioneDAO {
    private List<Partecipazione> partecipazioni = new ArrayList<>();

    public void save(Partecipazione partecipazione) {
        partecipazioni.add(partecipazione);
    }

    public List<Partecipazione> findAll() {
        return partecipazioni;
    }
}

