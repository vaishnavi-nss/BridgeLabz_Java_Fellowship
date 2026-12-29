package assisted_problems;
import java.util.Scanner;
public class CelsiusToFahrenheit
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        double c_temp=sc.nextDouble();
        double f_temp=(c_temp*(9.0/5.0))+32;
        System.out.println("Fahrenheit Temperature is" + f_temp);
        sc.close();
    }
}