// Problem 1 & 3
class MyCircle {
    float radius;

    public float area() {
        return (float) (Math.PI * this.radius * this.radius);
    }
}

class Cylinder extends MyCircle {
    float radius;
    float height;

    @Override
    public float area() {
        return (float) (2f * Math.PI * this.radius * (this.radius + this.height));
    }

    public float volume() {
        return (float) (Math.PI * this.radius * this.radius * this.height);
    }
}

// Problem 2 & 4
class MyRectangle2 {
    float length;
    float breadth;

    public float getLength() {
        return length;
    }

    public void setLength(float length) {
        this.length = length;
    }

    public float getBreadth() {
        return breadth;
    }

    public void setBreadth(float breadth) {
        this.breadth = breadth;
    }

    public float area() {
        return this.length * this.breadth;
    }
}

class Cuboid extends MyRectangle2 {
    float length;
    float breadth;
    float height;

    @Override
    public float getLength() {
        return length;
    }

    @Override
    public void setLength(float length) {
        this.length = length;
    }

    @Override
    public float getBreadth() {
        return breadth;
    }

    @Override
    public void setBreadth(float breadth) {
        this.breadth = breadth;
    }

    public float getHeight() {
        return height;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    @Override
    public float area() {
        return 2f * (this.length * this.breadth + this.breadth * this.height + this.length * this.height);
    }

    public float volume() {
        return this.length * this.breadth * this.height;
    }
}

// Problem 5
// Order of constructor execution
/*
    1. Base
    2. Derived1
    3. Derived2
*/

public class CWH_52_CH10_PS {
    public static void main(String[] args) {

    }
}
