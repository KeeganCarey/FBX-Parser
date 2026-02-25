package Objects;

import datatypes.Coord;
import datatypes.Quaternion;

public class DisplayCube {
    public static final double UNIT_SCALE = 6.25;
    private int id;
    private Coord scale;
    private Coord globalTranslation;
    private Coord localTranslation;
    private Quaternion rotation;

    private String name;
    private String texture;

    private int group;

    public DisplayCube(int id, String name, Coord[] vertices, Coord rotation, String texture, int group) {
        Coord scaling = new Coord(1/UNIT_SCALE, 1/UNIT_SCALE, 1/UNIT_SCALE);
        for (Coord c : vertices) {
            c.scale(scaling);
        }
        this.id = id;
        this.name = name;
        this.globalTranslation = vertices[6];
        this.localTranslation = new Coord();
        this.scale = Coord.difference(vertices[0], vertices[6]);
        this.rotation = new Quaternion(rotation);
        this.texture = texture;
        this.group = group;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Quaternion getRotation() {
        return rotation;
    }

    public void setRotation(Quaternion rotation) {
        this.rotation = rotation;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTexture() {
        return texture;
    }

    public void setTexture(String texture) {
        this.texture = texture;
    }

    public int getGroup() {
        return group;
    }

    public void setGroup(int group) {
        this.group = group;
    }

    public String getSummonCommand() {
        return "/summon block_display " +
                "~ ~1 ~ " +
                "{transformation:{" +
                "left_rotation:" + rotation + "," + // toString just happens to be already formatted correctly
                "right_rotation:[0f,0f,0f,1f]," +
                "scale:" + scale + "," +
                "translation:[0f,0f,0f]}," +
                "block_state:{Name:cobblestone_stairs}}";
    }
    public String toString() {
        return "name: " + name + "\n" +
        "id: " + id + "\n" +
        "mesh: cube \n" +
        "scale: " + scale + "\n" +
        "localTranslation: " + localTranslation + "\n" +
        "globalTranslation: " + globalTranslation + "\n" +
        "rotation: " + rotation  + "\n" +
        "texture: " + texture + "\n" +
        "group: " + group;
    }
}
