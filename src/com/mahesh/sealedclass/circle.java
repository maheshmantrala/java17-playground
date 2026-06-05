package com.mahesh.sealedclass;

public final class circle implements Shape {
	   private double radius;

	   public circle(double radius) {
	        this.radius = radius;
	    }
	   
	   public double radius() {
		  return radius; 
	   }

}
