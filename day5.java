/* problem statement : A number is lucky if all of its digits are 4 or 7.count the lucky numbers in the 
range[L,R]..two inclusive integers L and R are given as input. */
/*import java.util.*;
class day5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter lower and upper bounds:");

        long L = sc.nextLong();
        long R = sc.nextLong();

        int result = countLucky(L, R);

        System.out.println(result);

        sc.close();
    }
public static int countLucky(long L, long R) {
    int count = 0;

    for (long i = L; i <= R; i++) {
        long num = i;
        boolean lucky = true;

        while (num > 0) {
            long digit = num % 10;

            if (digit != 4 && digit != 7) {
                lucky = false;
                break;
            }

            num /= 10;
        }

        if (lucky) {
            count++;
        }
    }

    return count;
}
}*/
//another approach
/*public static int countDFS(long L, long R)
{
    return dfsHelper(4L, L, R) + dfsHelper(7L, L, R);
}
public static int dfsHelper(long curr, long L, long R)
{
    if(curr > R)
    {
        return 0;
    }
    int count = (curr >= L) ? 1 : 0;
    if(curr <= R / 10)
    {
        count+=dfsHelper(curr*10+4,L,R);
        count+=dfsHelper(curr*10+7,L,R);
    }
    return count;
}*/

/*
Problem Statement:
A number withk digits is an Armstrong number if the sum of each digit raised to the power K equals
the number itself (for example, 153 = 1^3+5^3+3^3). Print all Armstrong numbers in [L, R] or -1 if 
there are none.
Input: Two integers L and R.
Output: The Armstrong numbers, space-separated or -1.
constraints : 1<=L<=R<=10^7  */
import java.util.Scanner;

class ArmstrongNumber {

    static boolean isARmstrong(int number) {
        if (number < 0) {
            return false;
        }

        int original = number;
        int digits = String.valueOf(number).length();
        int sum = 0;

        do {
            int digit = number % 10;
            sum += (int) Math.pow(digit, digits);
            number /= 10;
        } while (number > 0);

        return sum == original;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (isARmstrong(number)) {
            System.out.println(number + " is an Armstrong number");
        } else {
            System.out.println(number + " is not an Armstrong number");
        }

        sc.close();
    }
}