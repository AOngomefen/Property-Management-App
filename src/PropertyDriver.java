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
        ManagementCompany company = new ManagementCompany("Campus Realty", "123-45-6789");

        // Create properties and add them to the company
        Property p1 = new Property("Apt 1", "Rockville", 1200.0, "Bob");
        Property p2 = new Property("Apt 2", "Silver Spring", 1500.0, "Carol");
        Property p3 = new Property("Condo 3", "Bethesda", 2000.0, "Dave");

        company.addProperty(p1);
        company.addProperty(p2);
        company.addProperty(p3);

        // Print the company info (demonstrates toString and aggregation)
        System.out.println("=== Original Company ===");
        System.out.println(company);
        System.out.println();

        // Demonstrate the copy constructor (deep copy)
        ManagementCompany companyCopy = new ManagementCompany(company);

        System.out.println("=== Copied Company ===");
        System.out.println(companyCopy);
        System.out.println();

        // Show that the copy is independent (deep copy verification)
        companyCopy.getProperty(0).setRentAmount(9999.0);

        System.out.println("After changing rent in the copy:");
        System.out.println("Original Apt 1 rent: " + company.getProperty(0).getRentAmount());
        System.out.println("Copied Apt 1 rent:   " + companyCopy.getProperty(0).getRentAmount());
        System.out.println();

        // Demonstrate the Property copy constructor
        Property originalProp = new Property("Studio 5", "Gaithersburg", 900.0, "Eve");
        Property copiedProp = new Property(originalProp);

        System.out.println("=== Property Copy Constructor Demo ===");
        System.out.println("Original: " + originalProp.getPropertyName());
        System.out.println("Copy:     " + copiedProp.getPropertyName());
        System.out.println();

        // Print total rent and property count
        System.out.println("Total properties: " + company.getPropertyCount());
        System.out.println("Total rent:       $" + company.totalRent());
    }
}
