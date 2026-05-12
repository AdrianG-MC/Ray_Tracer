package edu.up.gc;

import edu.up.gc.objects.Camera;
import edu.up.gc.objects.Object3D;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Scene {
    Camera camera;
    List<Object3D> objects;
    Color defaultColor;

    public Scene(Color defaultColor) {
        setDefaultColor(defaultColor);
        setObjects(new ArrayList<>());
    }


    public Camera getCamera() {
        return camera;
    }

    public void setCamera(Camera camera) {
        this.camera = camera;
    }

    public Color getDefaultColor() {
        return defaultColor;
    }

    public void setDefaultColor(Color defaultColor) {
        this.defaultColor = defaultColor;
    }

    public List<Object3D> getObjects() {
        if(objects == null) {
            objects = new ArrayList<>();
        }
        return objects;
    }

    public void setObjects(List<Object3D> objects) {
        this.objects = objects;
    }

    public void addObject(Object3D object){
        getObjects().add(object);
    }
}
