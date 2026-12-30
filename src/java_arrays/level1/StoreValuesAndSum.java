package java_arrays.level1;
import java.util.Scanner;
public class StoreValuesAndSum
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        double[] values = new double[10];
        double total = 0.0;
        int index = 0;
        while (true)
        {
            if (index == values.length)
            {
                break;
            }
            System.out.print("Enter a number (0 or negative to stop): ");
            double entry = input.nextDouble();
            if (entry <= 0)
            {
                break;
            }
            values[index] = entry;
            index++;
        }

        System.out.println("Stored numbers:");
        for (int i = 0; i < index; i++)
        {
            System.out.println(values[i]);
            total += values[i];
        }
        System.out.println("Total sum: " + total);
        input.close();
    }
}