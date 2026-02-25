package datatypes;

public class Coord {
    private double x, y, z;

    public Coord() {
        this.x = 0;
        this.y = 0;
        this.z = 0;
    }
    public Coord(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double getX() {
        return x;
    }
    public void setX(double x) {
        this.x = x;
    }
    public double getY() {
        return y;
    }
    public void setY(double y) {
        this.y = y;
    }
    public double getZ() {
        return z;
    }
    public void setZ(double z) {
        this.z = z;
    }

    public void add(Coord c2) {
        x += c2.getX();
        y += c2.getY();
        z += c2.getZ();
    }
    public void subtract(Coord c2) {
        x -= c2.getX();
        y -= c2.getY();
        z -= c2.getZ();
    }

    public void scale(Coord scaling) {
        x *= scaling.getX();
        y *= scaling.getY();
        z *= scaling.getZ();
    }

    public static Coord add(Coord c1, Coord c2) {
        return new Coord(c1.getX()+c2.getX(), c1.getY()+c2.getY(), c1.getZ()+c2.getZ());
    }
    public static Coord difference(Coord c1, Coord c2) {
        return new Coord(c1.getX()-c2.getX(), c1.getY()-c2.getY(), c1.getZ()-c2.getZ());
    }
    public String toString() {
        return "[" + x + ", " + y + ", " + z + "]";
    }
}
