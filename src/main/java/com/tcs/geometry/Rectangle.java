package com.tcs.geometry;

public class Rectangle implements Shape{

    private double length;
    private double breadth;

    public Rectangle() {

    }
    public Rectangle(double length,double breadth) {
        super();
        System.out.println("from Rectangle interface then parameterised constructor");
        this.length = length;
        this.breadth = breadth;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getBreadth() {
        return breadth;
    }

    public void setBreadth(double breadth) {
        this.breadth = breadth;
    }


    public double area() {
    	System.out.println("from Rectangle area()");
        return this.length*breadth;
    }

    public double perimeter() {
    	System.out.println("from Rectangle perimeter()");
        return (2*(length*breadth));

    }

}
