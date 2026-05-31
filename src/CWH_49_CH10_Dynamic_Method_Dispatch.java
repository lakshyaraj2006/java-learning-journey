class Phone {
    public void showTime() {
        System.out.println("Time is 7 pm");
    }

    public void on() {
        System.out.println("Turning on Phone...");
    }
}

class SmartPhone extends Phone {
    public void music() {
        System.out.println("Playing music...");
    }

    @Override
    public void on() {
        System.out.println("Turning on Smart Phone...");
    }
}

public class CWH_49_CH10_Dynamic_Method_Dispatch {
    public static void main(String[] args) {
//        Phone obj = new Phone();
//        SmartPhone smobj = new SmartPhone();
//        obj.name();

        Phone obj = new SmartPhone(); // Yes it is allowed
//        SmartPhone obj2 = new Phone(); // Not allowed

        obj.showTime();
        obj.on();
//        obj.music(); // Not allowed
    }
}
