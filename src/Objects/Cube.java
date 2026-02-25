package Objects;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.HashMap;

public class Cube {
    double[] origin, size, pivot, rotation;
    HashMap<String, double[]> attributes; // hashmap allows for easier parsing and another access option for the same arrays

    public Cube(JSONObject cube) {
        attributes = new HashMap<>();
        attributes.put("origin", origin = new double[3]);
        attributes.put("size", size = new double[3]);
        attributes.put("pivot", pivot = new double[3]);
        attributes.put("rotation", rotation = new double[3]);

        for (String key : attributes.keySet()) {
            if (cube.has(key)) {
                JSONArray jsonArray = cube.getJSONArray(key);
                for (int i = 0; i<size.length; i++) {
                    size[i] = jsonArray.getDouble(i);
                }
            }
        }


    }
}
