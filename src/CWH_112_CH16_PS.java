import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

//PS Q2
class MyDeprecated {
    @Deprecated
    void meth1() {
        System.out.println("I am method 1");
    }
}

//PS Q4
interface MyInt {
    void display();
}

public class CWH_112_CH16_PS {
    //PS Q3
    @SuppressWarnings("deprecation")
    public static void main(String[] args) {
//        MyDeprecated d = new MyDeprecated();
//        d.meth1();
//
//        MyInt i = () -> System.out.println("I am display");
//        i.display();

        //PS Q5
//        int i = 19;
//        String table = "";
//
//        for (int j = 0; j < 10; j++) {
//            table += i + "x" + (j+1) + "=" + i*(j+1);
//            table += "\n";
//        }
//        try {
//            FileWriter fileWriter = new FileWriter("MultiplicationTable.txt");
//
//            fileWriter.write(table);
//            fileWriter.close();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }

        //PS Q6
        File directory = new File("CWH_112_CH16_PS_Tables");

        if (!directory.exists()) {
            if (directory.mkdirs()) {
                System.out.println("Directory created successfully.");
            } else {
                System.out.println("Failed to create directory.");
            }
        } else {
            System.out.println("Directory already exists.");
        }

        for (int i = 2; i <= 9; i++) {
            StringBuilder table = new StringBuilder();

            for (int j = 1; j <= 10; j++) {
                table.append(i)
                        .append(" x ")
                        .append(j)
                        .append(" = ")
                        .append(i * j)
                        .append(System.lineSeparator());
            }

            String fileName = "MultiplicationTable of " + i + ".txt";

            try (FileWriter fileWriter = new FileWriter("CWH_112_CH16_PS_Tables/"+fileName)) {
                fileWriter.write(table.toString());
                System.out.println(fileName + " created.");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
