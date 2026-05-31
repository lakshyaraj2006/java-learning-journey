interface MyCamera {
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

interface MyWifi {
    String[] getNetworks();
    void connectToNetwork(String network);
}

class MyCellPhone {
    void callNumber(int phoneNumber) {
        System.out.println("Calling " + phoneNumber);
    }

    void pickCall() {
        System.out.println("Connecting...");
    }
}

class MySmartPhone extends MyCellPhone implements MyWifi, MyCamera {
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
}

public class CWH_57_CH11_Default_Methods {
    public static void main(String[] args) {
        MySmartPhone ms = new MySmartPhone();
        ms.record4KVideo();
        String[] ar = ms.getNetworks();

        for (String item: ar) {
            System.out.println(item);
        }
    }
}
