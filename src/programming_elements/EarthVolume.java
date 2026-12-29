package programming_elements;
public class EarthVolume
{
    public static void main(String[] args)
    {
        double radiusInKm=6378;
        double kmPerMile=1.6;
        double radiusInMiles=radiusInKm/kmPerMile;
        double volumeInKm3=(4.0/3.0) * Math.PI * Math.pow(radiusInKm, 3);
        double volumeInMiles3=(4.0 / 3.0) * Math.PI * Math.pow(radiusInMiles, 3);
        System.out.println("The volume of earth in cubic kilometers is " + volumeInKm3 + " and cubic miles is " + volumeInMiles3);
    }
}