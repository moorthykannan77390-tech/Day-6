import java.util.Scanner;

public class Programinglang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a Sentence:");
        String str = sc.nextLine();

        int i = str.length() - 1;

        while (i >= 0 && str.charAt(i) == ' ') {
            i--;
        }

        while (i >= 0 && str.charAt(i) != ' ') {
            i--;
        }

        String result = str.substring(0, i + 1);

        System.out.println("After Undo: " + result.trim());
    }
}