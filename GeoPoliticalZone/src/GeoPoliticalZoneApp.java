import GeoPoliticalZone.GeoPoliticalZone;

import java.util.Scanner;

public class GeoPoliticalZoneApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your state: ");
        String stateName = input.nextLine().trim();

        GeoPoliticalZone zone = GeoPoliticalZone.findZone(stateName);

        if (zone == null) {
            System.out.println(stateName + " is not a state in Nigeria.");
        } else {
            System.out.println(stateName + " is in the " + zone + " geo-political zone.");
        }
    }
}