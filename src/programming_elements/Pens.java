package programming_elements;
public class Pens
{
    public static void main(String[] args)
    {
        int pens=14;
        int students=3;
        int equal=pens/students;
        int left=pens%students;
        System.out.println("The Pen Per Student is" + " " + equal + "and the remaining pen not distributed is "+ left);
    }
}