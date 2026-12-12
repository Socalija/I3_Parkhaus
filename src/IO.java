import java.util.Scanner;

public class IO {

    public static void print(String x) {
        System.out.println(x);

    }

    public static void warten(){
        System.out.println("Enter drueken zum Fortfahren!");
        inputChar();
    }

    public static char inputChar(){
        Scanner scanner = new Scanner(System.in);
        char c = scanner.next().charAt(0);
        return c;
    }

    public static int inputInt(){
        Scanner scanner = new Scanner(System.in);
        int i = scanner.nextInt();
        return i;
    }

    public static void clear(){
        for (int i = 0; i < 20; i++) {
            System.out.println();
        }
    }
}
