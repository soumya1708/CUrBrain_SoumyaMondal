import java.util.Scanner;

public class Q28 {
    private static boolean isValidDirection(char c) {
        return c == 'N' || c == 'S' || c == 'E' || c == 'W';
    }

    public static boolean isValidDronePath(String log) {
        int left = 0;
        int right = log.length() - 1;

        while (left < right) {
            while (left < right && !isValidDirection(log.charAt(left))) {
                left++;
            }
            while (left < right && !isValidDirection(log.charAt(right))) {
                right--;
            }
            if (log.charAt(left) != log.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String log = sc.hasNextLine() ? sc.nextLine() : "";
        System.out.println(isValidDronePath(log));
        sc.close();
    }
}
