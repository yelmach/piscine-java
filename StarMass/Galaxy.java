import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

public class Galaxy {
    private List<CelestialObject> celestialObjects;

    public Galaxy() {
        celestialObjects = new ArrayList<CelestialObject>();
    }

    public List<CelestialObject> getCelestialObjects() {
        return celestialObjects;
    }

    public void addCelestialObject(CelestialObject celestialObject) {
        this.celestialObjects.add(celestialObject);
    }

    public HashMap<String, Integer> computeMassRepartition() {
        HashMap<String, Integer> map = new HashMap<>();

        for (CelestialObject obj : celestialObjects) {
            if (obj instanceof Star) {
                if (map.containsKey("Star")) {
                    map.put("Star", map.get("Star") + obj.getMass());
                } else {
                    map.put("Star", obj.getMass());
                }
            } else if (obj instanceof Planet) {
                if (map.containsKey("Planet")) {
                    map.put("Planet", map.get("Planet") + obj.getMass());
                } else {
                    map.put("Planet", obj.getMass());
                }
            } else {
                if (map.containsKey("Other")) {
                    map.put("Other", map.get("Other") + obj.getMass());
                } else {
                    map.put("Other", obj.getMass());
                }
            }
        }

        return map;
    }
}
