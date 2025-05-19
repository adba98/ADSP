package org.adsp.patterns.structural.Decorator;

public abstract class ShapeDecorator implements Shape {
    protected Shape decoratedShape;
    private String description;
    private boolean visible;

    public ShapeDecorator(Shape decoratedShape) {
        this.decoratedShape = decoratedShape;
    }

    public void draw() {
    }

    public String description() {
        return description;
    }
}
