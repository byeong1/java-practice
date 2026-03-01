package src;

public class StringClass {
    public static void main(String[] args) {
        // String str1 = "Hello, World!";
        // String str2 = "Hello, World!";

        // System.out.println("str1 : " + str1);
        // System.out.println("str2 : " + str2);

        // System.out.println("str1 == str2 : " + (str1 == str2));
        // System.out.println("str1.equals(str2) : " + str1.equals(str2));

        final String str1 = "A";

        System.out.println("str1 : " + str1);
        System.out.println(str1 + 0);
        System.out.println("Type of (str1 + 0) : " + (str1 + 0).getClass().getSimpleName());

        System.out.println('A' + 0);
        System.out.println("Type of ('A' + 0) : " + (char) ('A' + 0));

        System.out.println("A" + 0);
        System.out.println("Type of (\"A\" + 0) : " + ("A" + 0).getClass().getSimpleName());
        
    }
}
