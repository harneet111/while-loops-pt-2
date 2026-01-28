import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //first question//
        Scanner scanner = new Scanner(System.in);
        System.out.println("Pick a number and it will keep repeating until you enter 0:");
        int num = scanner.nextInt();
        while (num != 0) {
            System.out.println(num);
            System.out.println("Enter another number:");
            num = scanner.nextInt();
        }
        System.out.println("Program ended.");
        //second question//
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        while (!password.equals("admin")) {
            System.out.println("Wrong password, try again");
            System.out.print("Enter password: ");
            password = scanner.nextLine();
        }
        System.out.println("Access granted.");
        int count = 0;
        //third question//
        System.out.println("Enter numbers (0 to stop):");
        int h = scanner.nextInt();
        while (h != 0) {
            count++;
            h = scanner.nextInt();
        }
        System.out.println("You entered " + count + " numbers before 0.");
        scanner.close();
    }
}
