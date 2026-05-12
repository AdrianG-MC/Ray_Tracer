package edu.up.gc.tools;

// Simple generic class for any Ray
public class Ray {
    // Attributes
    private Vector3D origin;
    private Vector3D direction;

    //Constructor
    public Ray(Vector3D origin, Vector3D direction) {
        setOrigin(origin);
        setDirection(direction);
    }

    // Getters
    public Vector3D getDirection() {return direction;}
    public Vector3D getOrigin() {return origin;}

    // Setters
    public void setDirection(Vector3D direction) {this.direction = direction;}
    public void setOrigin(Vector3D origin) {this.origin = origin;}
}
