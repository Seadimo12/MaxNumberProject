import java.util.Scanner;
import java.util.ArrayList;

public class FindMaxFromUserList {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ArrayList<Integer> numbers = new ArrayList<>();

        System.out.println("How many numbers do you want to enter?");
        int count = scanner.nextInt();

        for (int i = 0; i < count; i++) {

            System.out.println("Enter number " + (i + 1) + ":");
            int number = scanner.nextInt();

            numbers.add(number);
        }

        int max = numbers.get(0);

        for (int i = 1; i < numbers.size(); i++) {
            if (numbers.get(i) > max) {

                max = numbers.get(i);
            }
        }

        System.out.println("The maximum number is: " + max);

        scanner.close();
    }
}