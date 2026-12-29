package assisted_problems;
import java.util.Scanner;
public class VolumeOfCylinder
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter radius: ");
        double r=sc.nextDouble();
        System.out.print("Enter height: ");
        double h=sc.nextDouble();
        double volume=Math.PI * Math.pow(r,2) * h;
        System.out.println("Volume of Cylinder is" + " " + volume);
        sc.close();
    }
}