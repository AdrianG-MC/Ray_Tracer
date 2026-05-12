package edu.up.gc.objects;

import edu.up.gc.tools.Intersection;
import edu.up.gc.tools.Ray;
import edu.up.gc.tools.Vector3D;

import java.awt.*;

public abstract class Object3D {
    private Color color;
    private Vector3D position;

    public Object3D(Vector3D position, Color color) {
        setColor(color);
        setPosition(position);
    }

    public Vector3D getPosition() {
        return position;
    }

    public void setPosition(Vector3D position) {
        this.position = position;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public abstract Intersection getIntersection(Ray ray);
}
