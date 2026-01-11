package com.eureka.inheritance.interfaces;

import java.math.BigDecimal;

public class Circle implements Shape {
    private BigDecimal radius;

    public Circle(BigDecimal radius) {
        this.radius = radius;
    }

    private Circle(){}

    public BigDecimal getRadius() {
        return radius;
    }

    @Override
    public String toString() {
        return "Circle{" +
                "radius=" + radius +
                '}';
    }

    /**
     * Calculates the area of a Circle.
     * This class is forced to override and implement this method as it is implementing the interface Shape
     * @return
     */
    @Override
    public BigDecimal calculateArea() {
        return radius.multiply(radius).multiply(new BigDecimal(Math.PI));
    }


}
