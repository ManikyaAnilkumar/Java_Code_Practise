package com.javaprogram.Oops.Polymorphism;

public class AreaCalculationOverloading {

	public double area(double radius)
	{
		double result = Math.PI * radius * radius;
		System.out.println("Area of Circle : "+result);
		return result;
		
	}
	
	public double area(double length,double breadth)
	{
		double result = length * breadth;
		System.out.println("Area of Rectangle : "+result);
		return result;
	
	}
	
	public double area(double base, double height, boolean isTriangle)
	{
		double result = 0.5 * base * height;
		System.out.println("Area of Traingle : "+result);
		return result;
		
	}
	
	public static void main(String[] args) {
		AreaCalculationOverloading cal = new AreaCalculationOverloading();
		//double circleArea =
				cal.area(0.5);
		//double circleRectangle = 
				cal.area(0.5, 0.8);
		//double circleTraingle = 
				cal.area(0.5, 0.7, true);
		
		//System.out.println("Area of Circle : "+circleArea);
		//System.out.println("Area of Rectangle : "+circleRectangle);
		//System.out.println("Area of Traingle : "+circleTraingle);
        
		
	}

}
