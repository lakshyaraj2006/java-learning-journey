public class CWH_14_CH3_String_Methods {
    public static void main(String[] args) {
        String name = "Lakshyaraj";
//        System.out.println(name);
        int value = name.length();
//        System.out.println(value);

        String lstring = name.toLowerCase();
//        System.out.println(lstring);
//        String ustring = name.toUpperCase();
//        System.out.println(ustring);

//        String nonTrimmedString = "     Lakshyaraj     ";
//        System.out.println(nonTrimmedString);
//        String trimmedString = nonTrimmedString.trim();
//        System.out.println(trimmedString);

//        System.out.println(name.substring(1));
//        System.out.println(name.substring(1, 5));

//        System.out.println(name.replace('r', 'p'));
//        System.out.println(name.replace("raj", "ier"));

//        System.out.println(name.startsWith("Lak"));
//        System.out.println(name.endsWith("Lak"));

        System.out.println(name.charAt(0));
        System.out.println(name.charAt(1));
        System.out.println(name.charAt(2));

        System.out.println(name.indexOf("r", 10));
        System.out.println(name.equals("Lakshyaraj"));
        System.out.println(name.equalsIgnoreCase("lakshyaraj"));

        System.out.println("I am escape sequence \t double quot");
    }
}
