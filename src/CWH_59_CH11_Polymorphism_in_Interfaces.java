interface MyCamera2 {
    void takeSnap();
    void recordVideo();
    private void greet() {
        System.out.println("Good Morning");
    }
    default void record4KVideo() {
        greet();
        System.out.println("Recording in 4K...");
    };
}

interface MyWifi2 {
    String[] getNetworks();
    void connectToNetwork(String network);
}

class MyCellPhone2 {
    void callNumber(int phoneNumber) {
        System.out.println("Calling " + phoneNumber);
    }

    void pickCall() {
        System.out.println("Connecting...");
    }
}

class MySmartPhone2 extends MyCellPhone2 implements MyWifi2, MyCamera2 {
    public void takeSnap() {
        System.out.println("Take snap");
    }

    public void recordVideo() {
        System.out.println("Taking snap");
    }

    public String[] getNetworks() {
        System.out.println("Getting List of Networks");
        return new String[]{"Harry", "Prashanth", "Anjali56"};
    }

    public void connectToNetwork(String network) {
        System.out.println("Connecting to " + network);
    }
    public void sampleMeth() {
        System.out.println("meth");
    }
}

public class CWH_59_CH11_Polymorphism_in_Interfaces {
    public static void main(String[] args) {
        MyCamera2 cam1 = new MySmartPhone2();
//        cam1.getNetworks(); --> not allowed
//        cam1.sampleMeth(); --> not allowed
        cam1.record4KVideo();

        MySmartPhone2 s = new MySmartPhone2();
        s.sampleMeth();
        s.record4KVideo();
        s.recordVideo();
        s.getNetworks();
        s.callNumber(7979);
    }
}
