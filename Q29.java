import java.util.Scanner;

public class Q29 {
    public static boolean validateClickstream(String target, String stream) {
        int i = 0;
        int j = 0;

        while (i < target.length() && j < stream.length()) {
            if (target.charAt(i) == stream.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == target.length();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String target = sc.hasNextLine() ? sc.nextLine() : "";
        String stream = sc.hasNextLine() ? sc.nextLine() : "";
        System.out.println(validateClickstream(target, stream));
        sc.close();
    }
}
