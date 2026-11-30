import java.util.*;

/*class Main {

    public static int countOfChocolate = 0;

    public static void chocolatesCount(int luckynum) {
        countOfChocolate += luckynum;
    }

    public static void luckyNumberChecking(int n) {
        if (n <= 9 && n >= 0) {
            chocolatesCount(n);
        } else {
            luckyNumberCalculation(n); 
        }
    }

    public static void luckyNumberCalculation(int n) {
        int luckynumSum = 0;
        int temp = n;
        while (temp > 0) {
            luckynumSum = luckynumSum + (temp % 10);
            temp = temp / 10;
        }
        luckyNumberChecking(luckynumSum); 
    }

    public static void formatingDOB(String date) {
        int digitSum = 0;
        for (int i = 0; i < date.length(); i++) {
            char ch = date.charAt(i);
            if (Character.isDigit(ch)) {
                digitSum += ch - '0'; 
            }
        }
        luckyNumberChecking(digitSum);
    }

    public static int listOfDOB(String[] datesOfChildren) {
        for (int i = 0; i < datesOfChildren.length; i++) { 
            formatingDOB(datesOfChildren[i]);
        }
        return countOfChocolate; 
    }

    public static void main(String[] args) {
        String[] s = {"1-3-2005", "4-11-2005"}; 
        System.out.println(listOfDOB(s)); 
    }
}*/

/*
Problem Statement:
Some prime numbers can be written as the sum of consecutive primes staring from 2. For example
5 = 2 + 3 and 17 = 2 + 3 + 5 + 7.Given N, count how many primes between 3 and N(inclusive) have this property.

Input: A single integer N (3 <= N <= 10^6)
Output: A single integer, the count of such primes between 3 and N(inclusive)
*/
public class Main
{
    //Task 1 : check whether the number is prime or not
    public boolean isPrime(int n)
    {
        if(n <= 1)
        {
            return false;
        }
        for(int i = 2; i <= Math.sqrt(n); i++)
        {
            if(n % i == 0)
            {
                return false;
            }
        }
        return true;
    }
    //Task 2 : Find and do sum of all the prime numbers between r1 and r2
    //check whether the sum == current number or not 
    private int countOfPrimes(int n)
    {
        int count = 0;
        int sum = 0;
        for(int i = 2; i <= n; i++)
        {
            if(isPrime(i))
            {
                sum += i;
                if(sum > n)
                {
                    break;
                }
                if(sum >= 3 && isPrime(sum))
                {
                    count++;
                }
            }
        }
        return count;
    }
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        Main obj = new Main();
        int number = scanner.nextInt();
        System.out.println(obj.countOfPrimes(number));
        scanner.close();
    }
}