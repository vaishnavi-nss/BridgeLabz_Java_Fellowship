package programming_elements;
import java.util.Scanner;
public class Price
{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter quantity: ");
        int units=input.nextInt();
        System.out.print("Enter price: ");
        int price = input.nextInt();
        double amount = units*price;
        System.out.println("The total purchase price is INR "+ amount+"if the quantity is "+units+"and unit price is INR "+ price);
        input.close();
    }
}