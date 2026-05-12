package edu.up.gc.tools;

//Class sets the components of any vector

public class Vector3D {
    // Attributes
    private double x, y, z;

    private static final Vector3D ZERO = new Vector3D(0.0, 0.0, 0.0);

    // Constructor
    public Vector3D(double x, double y, double z) {
        setX(x);
        setY(y);
        setZ(z);
    }

    // Getters
    public double getX() {return x;}
    public double getY() {return y;}
    public double getZ() {return z;}

    // Setters
    public void setY(double y) {this.y = y;}
    public void setX(double x) {this.x = x;}
    public void setZ(double z) {this.z = z;}

    // Special Methods
    public static Vector3D add(Vector3D v1, Vector3D v2) {
        return new Vector3D(v1.getX() + v2.getX(),
                v1.getY() + v2.getY(),
                v1.getZ() + v2.getZ());
    }

    public static Vector3D substract(Vector3D v1, Vector3D v2) {
        return new Vector3D(v1.getX() - v2.getX(),
                v1.getY() - v2.getY(),
                v1.getZ() - v2.getZ());
    }

    public static Vector3D scalarMultiplication(Vector3D vector, double scalar) {
        return new Vector3D(vector.getX() * scalar,
                vector.getY() * scalar,
                vector.getZ() * scalar);
    }

    public static double dotProduct(Vector3D v1, Vector3D v2) {
        return (v1.getX() * v2.getX()) + (v1.getY() * v2.getY()) + (v1.getZ() * v2.getZ());
    }

    public static Vector3D crossProduct(Vector3D v1, Vector3D v2) {
        return new Vector3D((v1.getY() * v2.getZ()) - (v1.getZ() * v2.getY()),
                (v1.getZ() * v2.getX()) - (v1.getX() * v2.getZ()),
                (v1.getX() * v2.getY()) - (v1.getY() * v2.getX()));
    }

    public static Vector3D normalize(Vector3D vector) {
        double magnitude = magnitude(vector);
        return new Vector3D(vector.getX() / magnitude,
                vector.getY() / magnitude,
                vector.getZ() / magnitude);
    }

    public static double magnitude(Vector3D vector) {
        return Math.sqrt(dotProduct(vector,vector));

    }

    public Vector3D clone() {
        return new Vector3D(getX(), getY(), getZ());
    }

    public static Vector3D ZERO() {
        return ZERO.clone();
    }


    @Override
    public String toString() {
        return "Vector3D {" +
                "x= " + getX() +
                "y= " + getY() +
                "z= " + getZ() +
                "}";
    }


}
