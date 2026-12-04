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
/*import java.util.Scanner;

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
}*/

/*
Problem Statement:
Given a time on an analog clock, find the smaller angle in degrees between the hour and minute hands.
Print the answer with exactly one decimal place. 
Input: Two in HH:MM format (12-hour clock)
output: The angle, with one decimal place
Constraints: 1 <= HH <= 12, 0 <= MM <= 59 */
import java.util.Scanner;
/*public class ClockAngle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter time in HH:MM format (12-hour clock):");
        String time = sc.nextLine();
        String[] parts = time.split(":");
        int HH = Integer.parseInt(parts[0]);
        int MM = Integer.parseInt(parts[1]);
        double angle = calculateAngle(HH, MM);
        System.out.printf("The smaller angle between the hour and minute hands is: %.1f degrees\n", angle);
        sc.close();
    }
    public static double calculateAngle(int HH, int MM)
    {
        double hourAngle = (HH % 12) * 30 + (MM * 0.5);
        double minuteAngle = MM * 6;
        double angle = Math.abs(hourAngle - minuteAngle);
        return Math.min(angle, 360 - angle);
    }
}*/
//another approach
/*public class ClockAngle
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter time in HH:MM format (12-hour clock):");
        String time = sc.nextLine();
        double angle = getAngleSimulation(time);
        System.out.printf("The smaller angle between the hour and minute hands is: %.1f degrees\n", angle);
        sc.close();
    }
    public static double getAngleSimulation(String time)
    {
        String[] parts = time.trim().split(":");
        int hours = Integer.parseInt(parts[0]) % 12;
        int minutes = Integer.parseInt(parts[1]);
        int totalMinutes = hours * 60 + minutes;
        double hourAngle = 0.0;
        double minuteAngle = 0.0;
        for(int i = 0; i < totalMinutes; i++)
        {
            hourAngle = (hourAngle + 0.5) % 360.0;
            minuteAngle = (minuteAngle + 6.0) % 360.0;
        }
        double diff = Math.abs(hourAngle - minuteAngle);
        return Math.min(diff,360.0 - diff);
    }
}*/

/*
Problem Statement:
Rearrange the digits of N to form the smallest number that is strictly greater than N.
If no such arrangement exits, print 'Not Possible'
INput: A single number N(as a String)
Output: The next bigger number, or 'Not Possible'.
Constraints: 1 <= number of digits <= 10^5 
Steps:
1.Sort the digits of N in ascending order to start from the smallest permutation.
2.Recursively generate all distinct permutations using backtracking
3.Whenever a permutation is strictly greater than N(via string.compareTo()),track the minimum valid one.
4.If none is found ,return 'Not possible'.
Time Complexity: O(n! * n) where n is the number of digits.
Space Complexity: O(n) for the recursive call stack.
 */
public class NextBiggerNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        String N = sc.nextLine();
        String result = nextBiggerNumber(N);
        System.out.println(result);

        sc.close();
    }

    public static String nextBiggerNumber(String N) {
        char[] digits = N.toCharArray();
        int n = digits.length;

        int i = n - 2;
        while (i >= 0 && digits[i] >= digits[i + 1]) {
            i--;
        }

        if (i < 0) {
            return "Not Possible";
        }

        int j = n - 1;
        while (digits[j] <= digits[i]) {
            j--;
        }

        swap(digits, i, j);
        reverse(digits, i + 1, n - 1);

        return new String(digits);
    }

    private static void swap(char[] arr, int i, int j) {
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private static void reverse(char[] arr, int start, int end) {
        while (start < end) {
            swap(arr, start, end);
            start++;
            end--;
        }
    }
}