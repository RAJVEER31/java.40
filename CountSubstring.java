import java.util.Scanner;
public class CountSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the string");
        String s1 = sc.nextLine();
        System.out.println("Enter the substring");
        String s2 = sc.nextLine();
        int n = counting(s1,s2);
        System.out.println("substring got repeated "+n+" times");
    }

    public static int counting(String s1, String s2) {
        int count = 0;
        int index = 0;
        while (index >= 0){
            index = s1.indexOf(s2,index);
            if (index >= 0){
                count++;
                index += s2.length();
            }
        }
        return count;
    }
}
