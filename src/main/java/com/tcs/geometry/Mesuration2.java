package com.tcs.geometry;

public class Mesuration2 {

    Shape shape;    //dependency

    public Mesuration2() {
    }

	public Shape getShape() {
		System.out.println("from mesuration getShape() method");
		return shape;
	}

	public void setShape(Shape shape) {
		System.out.println("from mesuration setShape() method");
		this.shape = shape;
	}

    /* this will takes default constructor then will get NullPointerException to resolve this issue we have to inject particular constructor to it 
    public Mesuration(Shape shape) {
        this.shape = shape;
    }*/ //that is we can use Rectangle or Cirle as constructors to inject 
    
    public Mesuration2(Rectangle rect) {
    	System.out.println("from mesuration() parameterised constructor");
        this.shape = rect;
    }
    
    public void myInit() {
    System.out.println("from init()");	
    }
    
    public void myDestroy() {
    	System.out.println("from destroy()");
    	
    }
    
    public double callArea(){
    	System.out.println("from mesuration callArea() method");
        return shape.area();
    }
    public double callPerimeter(){
    	System.out.println("from mesuration callPerimeter() method");
        return shape.perimeter();

    }
}

