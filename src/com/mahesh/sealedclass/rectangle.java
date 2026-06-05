package com.mahesh.sealedclass;

public final class rectangle implements Shape {
	private final double width;
    private final double height;

    public rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double width() {
        return width;
    }

    public double height() {
        return height;
    }
}
