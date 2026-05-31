class MyThr extends Thread {
    public MyThr(String name) {
        super(name);
    }

    public void run() {
        int i = 34;
        System.out.println("Thank you");
//        while (i > 0) {
//            System.out.println("I am a thread");
//            i--;
//        }
    }
}

public class CWH_73_CH13_Thread_Constructor {
    public static void main(String[] args) {
        MyThr t1 = new MyThr("Harry");
        MyThr t2 = new MyThr("Ram Candr");
        t1.start();
        t2.start();

        System.out.println("The id of the thread t1 is " + t1.threadId());
        System.out.println("The name of the thread t1 is " + t1.getName());
        System.out.println("The name of the thread t2 is " + t2.getName());
        System.out.println("The id of the thread t2 is " + t2.threadId());
    }
}
