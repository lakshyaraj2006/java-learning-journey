// PS - 1
abstract class Pen {
    abstract void write();
    abstract void refill();
}

// PS - 2
class FountainPen extends Pen {
    void write() {
        System.out.println("Write");
    };

    void refill() {
        System.out.println("Refill");
    };

    void changeNib() {
        System.out.println("Changing the Nib");
    };
}

// PS - 3
interface BasicAnimal {
    void eat();
    void sleep();
}

class Monkey {
    void jump() {
        System.out.println("Jumping...");
    }

    void bite() {
        System.out.println("Biting...");
    }
}

class Human extends Monkey implements BasicAnimal {
    public void sleep() {
        System.out.println("Sleeping...");
    }

    public void eat() {
        System.out.println("Eating...");
    }
}

// PS - 4
abstract class Telephone {
    abstract void ring();
    abstract void lift();
    abstract void disconnect();
}

public class CWH_60_CH11_PS {
    public static void main(String[] args) {
        FountainPen pen = new FountainPen();
        pen.changeNib();

        Human harry = new Human();
        harry.sleep();

        Monkey m1 = new Human();
        m1.jump();
        m1.bite();
//        m1.speak();

        BasicAnimal lovish = new Human();
//        lovish.speak();
        lovish.eat();
        lovish.sleep();
    }
}
