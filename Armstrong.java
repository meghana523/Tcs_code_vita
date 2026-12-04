import java.util.ArrayList;
import java.util.Scanner;

class Armstrong {
    static boolean isArmstrong(int number) {
        if (number < 0) {
            return false;
        }

        int original = number;
        ArrayList<Integer> digits = new ArrayList<>();

        do {
            digits.add(number % 10);
            number /= 10;
        } while (number > 0);

        int sum = 0;
        for (int digit : digits) {
            int power = 1;
            for (int i = 0; i < digits.size(); i++) {
                power *= digit;
            }
            sum += power;
        }

        return sum == original;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (isArmstrong(number)) {
            System.out.println(number + " is an Armstrong number");
        } else {
            System.out.println(number + " is not an Armstrong number");
        }

        sc.close();
    }
}