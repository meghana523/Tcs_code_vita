import java.util.List;
import java.util.ArrayList;
//import java.util.Scanner;

/*public class Day1
{
    private static boolean isLucky(int number)
    {
        if (number < 1)
        {
            return false;
        }

        int position = 2;

        // Task 1: Check whether the number is removed at each position.
        while (position <= number)
        {
            if (number % position == 0)
            {
                return false;
            }

            // Task 2: Count only the numbers that survive this elimination.
            number -= number / position;
            position++;
        }

        // Task 3: The number survives every elimination.
        return true;
    }

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        if (isLucky(number))
        {
            System.out.println(number + " is a lucky number");
        }
        else
        {
            System.out.println(number + " is not a lucky number");
        }

        scanner.close();
    }
}*/

/*
Problem statement:
Given a date of birth as an integer, calculate the single digit "lucky number"
(digit root) by repeatedly summing its digits until a single digit(1-9) REMAINS.

Sample input : dob = 111299
Sample output : 6 (1+1+1+2+9+9=23-> 2+3 = 5) -> Note : 1+1+1+2+9+9 = 23 -> 2+3 = 5

Time cmplexity : O(log10(dob))-proportional to the number of digits in dob
Space complexity : O(1) - uses a constant amount of extra variables

Analysis :
Divide problem into subproblems/ sub task
1) find the lucky number
2) sum of lucky numbers
3) convert the DOB into integer
Chacolate Distribution
*/
public class Day1
{
    //1)find the lucky numbers
    public int getLuckyNumber(int dob)
    {
        int luckyNumber = 0;
        while (dob > 0)
        {
            int rem = dob % 10;
            luckyNumber += rem;
            dob /= 10;
            if(dob == 0 && luckyNumber > 9)
            {
                dob = luckyNumber;
                luckyNumber = 0;
            }
        }
        return luckyNumber;
    }
    //2)sum of lucky number
    public int getNumberOfChacolates(List<Integer> dateOfBirths)
    {
        int count = 0;
        int size = dateOfBirths.size();
        for(int i=0; i<size; i++)
        {
            count = count + getLuckyNumber(dateOfBirths.get(i));
        }
        return count;
    }
    //3)convert the DOBs into list of integers
    private List<Integer> convertDOB(List<String> dateOfBirthsInString)
    {
        List<Integer> dateOfBirthsInInteger = new ArrayList<>();
        for(int i = 0; i < dateOfBirthsInString.size(); i++)
        {
            dateOfBirthsInInteger.add(Integer.parseInt(dateOfBirthsInString.get(i).trim().replace("-","").replace("/","")));
        }
        return dateOfBirthsInInteger;
    }
    public int getNumberOfChacolatesStrings(List<String> dateOfBirths)
    {
        List<Integer> dobIntegers = convertDOB(dateOfBirths);
        return getNumberOfChacolates(dobIntegers);
    }
    public static void main(String[] args)
    {
        Day1 obj = new Day1();
        List<String> dobs = List.of("111299","250890");
        System.out.println("Total Chocolates :" + obj.getNumberOfChacolatesStrings(dobs));
    }
}
