// Problem 1
class Employee1 {
    int salary;
    String name;

    public int getSalary() {
        return salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        name = name;
    }
}

// Problem 2
class cellPhone {
    public void isVibrating() {
        System.out.println("Vibrating...");
    }

    public void isRinging() {
        System.out.println("Ringing...");
    }
}

// Problem 3
class Square {
    float side;

    public void area() {
        System.out.printf("Area of the square = %f sq. units", side*side);
    }

    public void perimeter() {
        System.out.printf("Perimeter of the square = %f units", 4*side);
    }
}

// Problem 4
class Rectangle {
    float length;
    float breadth;

    public void area() {
        System.out.printf("Area of the rectangle = %f sq. units", length*breadth);
    }

    public void perimeter() {
        System.out.printf("Perimeter of the rectangle = %f units", 2*(length+breadth));
    }
}

// Problem 5
class TommyVecetti {
    public void hitting() {
        System.out.println("hitting...");
    }

    public void running() {
        System.out.println("running...");
    }

    public void firing() {
        System.out.println("firing...");
    }
}

//Problem 6
class Circle {
    float radius;

    public void area() {
        System.out.printf("Area of the circle = %f sq. units", Math.PI * (radius*radius));
    }

    public void circumference() {
        System.out.printf("Circumference of the circle = %f units", (2*Math.PI) * radius);
    }
}

public class CWH_39_CH8_PS {
    public static void main(String[] args) {

    }
}
