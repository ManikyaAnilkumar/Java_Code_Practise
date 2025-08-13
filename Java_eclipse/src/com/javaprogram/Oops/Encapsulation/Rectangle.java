package com.javaprogram.Oops.Encapsulation;

class Area{
	private double length;
	private double width;
	public double getLength() {
		return length;
	}
	public void setLength(double length) {
		this.length = length;
	}
	public double getWidth() {
		return width;
	}
	public void setWidth(double width) {
		this.width = width;
	}
	
	public double areaCalculate() {
		return length * width;
	}
}

public class Rectangle {

	public static void main(String[] args) {
		Area a = new Area();
		a.setLength(10.5);
		a.setWidth(7.6);
		
		System.out.println("Area of recatngle is :"+a.areaCalculate());
	}

}
