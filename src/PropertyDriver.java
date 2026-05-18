/*
 * Class: CMSC203
 * Instructor:
 * Description: Console-based driver that demonstrates the Property and
 *              ManagementCompany classes. Creates a company, adds properties,
 *              and prints company info including total rent.
 * Due: MM/DD/YYYY
 * Platform/compiler: Java
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: __________
 */

public class PropertyDriver {

    /**
     * Main method that creates a ManagementCompany, adds properties,
     * demonstrates the copy constructor, and prints results.
     *
     * @param args command line arguments (not used)
     */
    public static void main(String[] args) {

        // Create a management company
        ManagementCompany mc = new ManagementCompany("SunBelt Realty", "TX-98765");

        // Create properties and add them to the company
        Property p1 = new Property("Sunny Villa", "Rockville", 1500.00, "John Smith");
        Property p2 = new Property("Oak House", "Bethesda", 2000.00, "Jane Doe");
        Property p3 = new Property("River View", "Gaithersburg", 1800.00, "Bob Lee");

        mc.addProperty(p1);
        mc.addProperty(p2);
        mc.addProperty(p3);

        // Create p4 as a copy of p1 using the Property copy constructor
        Property p4 = new Property(p1);
        mc.addProperty(p4);

        // Print the company info (demonstrates toString and aggregation)
        System.out.println(mc.toString());

        // Print total property count and total rent
        System.out.println("Total Properties: " + mc.getPropertyCount());
        System.out.println("Total Rent: " + mc.totalRent());
    }
}
