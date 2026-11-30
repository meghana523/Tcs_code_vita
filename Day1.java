import java.util.Scanner;

public class Day1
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
}

/*


Analysis :
Divide problem into subproblems/ sub task
1) find the lucky number
2) sum of lucky numbers
3) convert the DOB into integer
Chacolate Distribution
*/
//1)find the lucky numbers
public int getLuckyNumber(int dob)
{

}
//2)sum of lucky number
public int getNumberOfChacoates(List<Integer> dateOfBirths)
{
    int count = 0;
    int size = dateOfBirths.size();
    for(int i=0; i<size; i++)
    {
        count = count + getLuckyNumber(dateOfBirths.get(0));
    }
    return count;
}
private List<Integer> dateOfBirths convertDOB(List<String> dateOfBirths)
{
    
}
public int getNumberOfChacolates(List<String> dateOfBirths)
{
    List<Integer> dateOfBirths = convertDOB(List<String> dateOfBirths);
}
//3)convert the DOBs into list of integers
