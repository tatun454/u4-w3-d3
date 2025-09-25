package Jason;

import java.util.ArrayList;
import java.util.List;

public class LocationDAO {
    private List<Location> locations = new ArrayList<>();

    public void save(Location location) {
        locations.add(location);
    }

    public List<Location> findAll() {
        return locations;
    }
}

