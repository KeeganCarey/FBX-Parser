package datatypes;

public class Quaternion {
    private double x, y, z, w;

    public static void main(String[] args) {
        // [ 0.3826834, 0, 0, 0.9238795 ]
        Quaternion q = new Quaternion(new Coord(45, 45, 45));
        System.out.println(q);
    }

    public static Quaternion multiply(Quaternion q1, Quaternion q2) {
        double w = q1.getW() * q2.getW() - q1.getX() * q2.getX() - q1.getY() * q2.getY() - q1.getZ() * q2.getZ();  // 1
        double x = q1.getW() * q2.getX() + q1.getX() * q2.getW() + q1.getY() * q2.getZ() - q1.getZ() * q2.getY();  // i
        double y = q1.getW() * q2.getY() - q1.getX() * q2.getZ() + q1.getY() * q2.getW() + q1.getZ() * q2.getX();  // j
        double z = q1.getW() * q2.getZ() + q1.getX() * q2.getY() - q1.getY() * q2.getX() + q1.getZ() * q2.getW();
        return new Quaternion(x, y, z, w);
    }

    public Quaternion(double x, double y, double z, double w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }



    // [ 0.1464466, 0.3535534, 0.3535534, 0.8535534 ]
    public Quaternion(Coord euler) {
        // apply x rotation to this quaternion
        w = Math.cos(Math.toRadians(euler.getX())/2);
        x = Math.sin(Math.toRadians(euler.getX())/2);
        y= 0;
        z = 0;

        // define y and z rotation quaternions
        Quaternion yRot = new Quaternion(0, Math.sin(Math.toRadians(euler.getY())/2), 0, Math.cos(Math.toRadians(euler.getY())/2));
        Quaternion zRot = new Quaternion(0, 0, Math.sin(Math.toRadians(euler.getZ())/2), Math.cos(Math.toRadians(euler.getZ())/2));

        // combine y and z rot with this quaternion by multiplying
        multiply(yRot);
        multiply(zRot);
    }

    public void multiply(Quaternion q2) {
        double oldw = w;
        double oldx = x;
        double oldy = y;
        double oldz = z;
        w = oldw * q2.getW() - oldx * q2.getX() - oldy * q2.getY() - oldz * q2.getZ();  // 1
        x = oldw * q2.getX() + oldx * q2.getW() + oldy * q2.getZ() - oldz * q2.getY();  // i
        y = oldw * q2.getY() - oldx * q2.getZ() + oldy * q2.getW() + oldz * q2.getX();  // j
        z = oldw * q2.getZ() + oldx * q2.getY() - oldy * q2.getX() + oldz * q2.getW();   // k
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

    public double getW() {
        return w;
    }

    public void setW(double w) {
        this.w = w;
    }

    public String toString() {
        return "[" + x + ", " + y + ", " + z + ", " + w + "]";
    }
}
