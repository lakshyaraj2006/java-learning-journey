package com.codewithharry.shape;
import java.util.Scanner;

/*
*** WRITE THIS CODE IN NOTEPAD ***
You have to create a package named com.codewithharry.shape
This package individual classes for rectangle, square, circle, cylinder, sphere
These classes should use inheritance to properly manage the code!
Include methods like volume, surface area and getters/setters for dimensions
*/

class Rectangle {
	protected double length;
	protected double width;

	public void setLength(double length) {
		this.length = length;
	}

	public double getLength() {
		return this.length;
	}

	public void setWidth(double width) {
		this.width = width;
	}

	public double getWidth() {
		return this.width;
	}

	public double surfaceArea() {
		return this.length * this.width;
	}
}

class Square extends Rectangle {
	public void setSide(double side) {
		this.length = side;
		this.width = side;
	}
}

class Circle {
	protected double radius;

	public void setRadius(double radius) {
		this.radius = radius;
	}

	public double getRadius() {
		return this.radius;
	}

	public double surfaceArea() {
		return Math.PI * this.radius * this.radius;
	}
}

class Cylinder extends Circle {
	private double height;

	public void setHeight(double height) {
		this.height = height;
	}

	public double getHeight() {
		return this.height;
	}

	public double volume() {
		return Math.PI * this.radius * this.radius * this.height;
	}

	public double surfaceArea() {
		return 2d * Math.PI * this.radius * (this.radius + this.height);
	}
}

class Sphere extends Circle {
	public double volume() {
		return (4d/3d) * Math.PI * this.radius * this.radius * this.radius;
	}

	public double surfaceArea() {
		return 4d * Math.PI * this.radius * this.radius;
	}
}


public class CWH_68_Exercise_05 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		// 1. Rectangle
		// Rectangle rect = new Rectangle();
		// System.out.print("Enter length of rectangle: ");
		// rect.setLength(sc.nextDouble());
		// sc.nextLine();

		// System.out.print("Enter width of rectangle: ");
		// rect.setWidth(sc.nextDouble());
		// sc.nextLine();

		// System.out.println("Area of the rectangle is: " + rect.surfaceArea() + " sq. units");

		// 2. Square
		// Square sq = new Square();
		// System.out.print("Enter side of square: ");
		// sq.setSide(sc.nextDouble());
		// sc.nextLine();

		// System.out.println("Area of the square is: " + sq.surfaceArea() + " sq. units");

		// 3. Circle
		// Circle cr = new Circle();
		// System.out.print("Enter radius of the circle: ");
		// cr.setRadius(sc.nextDouble());
		// sc.nextLine();

		// System.out.println("Area of the circle is: " + cr.surfaceArea() + " sq. units");

		// 4. Cylinder
		// Cylinder cy = new Cylinder();
		// System.out.print("Enter radius of the cylinder: ");
		// cy.setRadius(sc.nextDouble());
		// sc.nextLine();

		// System.out.print("Enter height of the cylinder: ");
		// cy.setHeight(sc.nextDouble());
		// sc.nextLine();

		// System.out.println("Volume of the cylinder is: " + cy.volume() + " cu. units");
		// System.out.println("Surface area of the cylinder is: " + cy.surfaceArea() + " sq. units");

		// 5. Sphere
		Sphere sph = new Sphere();
		System.out.print("Enter radius of the sphere: ");
		sph.setRadius(sc.nextDouble());
		sc.nextLine();

		System.out.println("Volume of the sphere is: " + sph.volume() + " cu. units");
		System.out.println("Surface area of the sphere  is: " + sph.surfaceArea() + " sq. units");
	}
}
