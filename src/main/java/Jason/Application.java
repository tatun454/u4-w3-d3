package Jason;

import java.time.LocalDate;

public class Application {
    public static void main(String[] args) {
        // DAO
        PersonaDAO personaDAO = new PersonaDAO();
        LocationDAO locationDAO = new LocationDAO();
        EventoDAO eventoDAO = new EventoDAO();
        PartecipazioneDAO partecipazioneDAO = new PartecipazioneDAO();

        // Crea una persona
        Persona persona = new Persona(Long.valueOf(1), "Mario", "Rossi", "mario.rossi@email.com", LocalDate.of(1990, 5, 20), 'M');
        personaDAO.save(persona);

        // Crea una location
        Location location = new Location(Long.valueOf(1), "Centro Congressi", "Roma");
        locationDAO.save(location);

        // Crea un evento
        Evento evento = new Evento(Long.valueOf(1), "Conferenza Java", location);
        eventoDAO.save(evento);

        // Crea una partecipazione
        Partecipazione partecipazione = new Partecipazione(Long.valueOf(1), persona, evento, Partecipazione.Stato.CONFERMATA);
        partecipazioneDAO.save(partecipazione);

        // Collega la partecipazione a persona ed evento
        persona.getListaPartecipazioni().add(partecipazione);
        evento.getPartecipazioni().add(partecipazione);

        // Output di verifica
        System.out.println("Persona salvata: " + persona.getNome() + " " + persona.getCognome());
        System.out.println("Location salvata: " + location.getNome() + ", " + location.getCitta());
        System.out.println("Evento salvato: " + evento.getNome() + " presso " + evento.getLocation().getNome());
        System.out.println("Partecipazione: " + persona.getNome() + " partecipa a " + evento.getNome() + " [" + partecipazione.getStato() + "]");
    }
}
