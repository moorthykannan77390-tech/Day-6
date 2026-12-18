import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Sentence 1:");
        String s1 = sc.nextLine();

        System.out.println("Enter Sentence 2:");
        String s2 = sc.nextLine();

        s1 = s1.replace(" ", "").toLowerCase();
        s2 = s2.replace(" ", "").toLowerCase();

        char[] a = s1.toCharArray();
        char[] b = s2.toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        if (Arrays.equals(a, b)) {
            System.out.println("Both sentences are Anagrams");
        } else {
            System.out.println("Both sentences are Not Anagrams");
        }
    }
}