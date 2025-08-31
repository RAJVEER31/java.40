import java.util.Scanner;
public class SubstringIdentify {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
        System.out.println("Enter the string");
        String s1 = sc.nextLine();
        System.out.println("Enter the substring");
        String s2 = sc.nextLine();
        if (Esubstring(s1,s2)) {
            System.out.println(s2+" is a substring of "+s1);
        }else{
            System.out.println(s2+" is not a substring of "+s1);
        }
    }

    public static boolean Esubstring(String s1, String s2) {
        int index = s1.indexOf(s2);
        return index >= 0;
    }
}
