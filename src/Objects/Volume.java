package Objects;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;


public class Volume {
    JSONObject rawVolume; // just the raw json object if its needed
    String name;
    ArrayList<Volume> children;
    Cube[] cubes;

    public Volume(String name) {
        this.rawVolume = null;
        this.name = name;
        this.children = new ArrayList<>();
        this.cubes = null;
    }

    public Volume(JSONObject rawVolume) {
        this.rawVolume = rawVolume;
        this.name = rawVolume.getString("name");
        this.children = new ArrayList<>();
        this.cubes = null;
        if (rawVolume.has("cubes")) {
            JSONArray cubeArray = rawVolume.getJSONArray("cubes");
            cubes = new Cube[cubeArray.length()];
            for (int i = 0; i<cubeArray.length(); i++) {
                cubes[i] = new Cube(cubeArray.getJSONObject(i));
            }

        }
    }


    public String getName() {return name;}
    public ArrayList<Volume> getChildren() {return children;}

    public void appendChildren(ArrayList<Volume> children) {
        this.children.addAll(children);
    }

    public void setName(String name) {this.name = name;}

    @Override
    public String toString(){
        String str = name + ((cubes != null) ? " (cubes: " + cubes.length + ")" : "");
        for (Volume v : children) {
            str += "\n   " + v.toString().replace("\n", "\n   ");
        }
        return str;
    }

}
