// Problem 1, 2 & 3
class MyCylinder {
    int radius;
    int height;

    public MyCylinder(int radius, int height) {
        this.radius = radius;
        this.height = height;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public int getRadius() {
        return radius;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getHeight() {
        return height;
    }

    public double surfaceArea() {
        return 2*Math.PI*radius*height + 2*Math.PI*radius*radius;
    }

    public double volume() {
        return Math.PI*radius*radius*height;
    }
}

// Problem 4
class MyRectangle {
    int length;
    int breadth;

    public MyRectangle() {
        this.length = 4;
        this.length = 5;
    }

    public MyRectangle(int length, int breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    public int getLength() {
        return length;
    }

    public int getBreadth() {
        return breadth;
    }
}

// Problem 5
class MySphere {
    int radius;

    public int getRadius() {
        return radius;
    }

    public void setRadius(int radius) {
        this.radius = radius;
    }

    public double surfaceArea() {
        return 4 * Math.PI * radius * radius;
    }

    public double volume() {
        return (4d/3d) * Math.PI * radius * radius * radius;
    }
}

public class CWH_44_CH9_PS {
    public static void main(String[] args) {

    }
}
