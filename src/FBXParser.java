import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import Objects.Volume;
import org.json.*;

public class FBXParser {
    public static void main(String[] args) {
        String filePath = "C:\\Users\\fired\\Downloads\\Ak_Rosmontis_1\\main.json"; // Replace with the actual path
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String allLines = "";
            String line;
            while ((line = reader.readLine()) != null) {
                allLines += line + "\n"; // technically dont need to do this but it makes it more readable when printed out
            }
            //System.out.println(allLines);

            JSONObject json = new JSONObject(allLines);
            JSONArray bones = json.getJSONArray("minecraft:geometry").getJSONObject(0).getJSONArray("bones");

            HashMap<String, ArrayList<Volume>> parentGroups = new HashMap<>();

            Volume root = null;
            for (int i = 0; i<bones.length(); i++) {
                JSONObject volume = bones.getJSONObject(i); // it can have more than one cube
                System.out.println(volume.get("name"));

                String parent;
                try { //needs a try catch because it throws exeption if not found instead of null
                    parent = volume.getString("parent");
                } catch (Exception ignored) { // root has no parent
                    root = new Volume(volume);
                    continue;
                }

                if (!parentGroups.containsKey(parent)) { // if parent not already listed
                    parentGroups.put(parent, new ArrayList<Volume>());
                }
                parentGroups.get(parent).add(new Volume(volume));

            }

            ArrayList<Volume> volumes = new ArrayList<>(); //put all the volumes in here for easy referencing
            for (ArrayList<Volume> parentGroup: parentGroups.values()) {
                volumes.addAll(parentGroup);
            }
            volumes.add(root);

            for (Volume v : volumes) {
                if (parentGroups.containsKey(v.getName())) {
                    v.appendChildren(parentGroups.get(v.getName())); // append children
                }
            }

            System.out.println(root);

        } catch (Exception e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }

}
