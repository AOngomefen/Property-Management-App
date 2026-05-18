/*
 * Class: CMSC203
 * Instructor:
 * Description: Represents a management company that manages an array of
 *              Property objects. Supports adding properties, calculating
 *              total rent, and deep copying via a copy constructor.
 * Due: MM/DD/YYYY
 * Platform/compiler: Java
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: __________
 */

public class ManagementCompany {

    public static final int MAX_PROPERTIES = 5;

    private String name;
    private String taxId;
    private Property[] properties;
    private int propertyCount;

    /**
     * Parameterized constructor that sets the company name and tax ID.
     * Initializes the properties array and sets count to zero.
     *
     * @param name  the name of the management company
     * @param taxId the tax ID of the company
     */
    public ManagementCompany(String name, String taxId) {
        this.name = name;
        this.taxId = taxId;
        this.properties = new Property[MAX_PROPERTIES];
        this.propertyCount = 0;
    }

    /**
     * Copy constructor that creates a deep copy of another ManagementCompany.
     * Each Property in the array is copied using the Property copy constructor.
     *
     * @param other the ManagementCompany to copy
     */
    public ManagementCompany(ManagementCompany other) {
        this.name = other.name;
        this.taxId = other.taxId;
        this.propertyCount = other.propertyCount;
        this.properties = new Property[MAX_PROPERTIES];

        for (int i = 0; i < other.propertyCount; i++) {
            this.properties[i] = new Property(other.properties[i]);
        }
    }

    /**
     * Adds a property to the array by making a copy of the given Property.
     * Returns the index where the property was added, or -1 if the array is full.
     *
     * @param p the Property to add
     * @return the index of the added property, or -1 if the array is full
     */
    public int addProperty(Property p) {
        if (propertyCount >= MAX_PROPERTIES) {
            return -1;
        }

        properties[propertyCount] = new Property(p);
        int index = propertyCount;
        propertyCount++;
        return index;
    }

    /**
     * Calculates and returns the total rent of all properties.
     *
     * @return the sum of all property rent amounts
     */
    public double totalRent() {
        double total = 0.0;
        for (int i = 0; i < propertyCount; i++) {
            total += properties[i].getRentAmount();
        }
        return total;
    }

    /**
     * Returns the number of properties currently managed.
     *
     * @return the property count
     */
    public int getPropertyCount() {
        return propertyCount;
    }

    /**
     * Returns the Property at the given index.
     *
     * @param index the index of the property to retrieve
     * @return the Property at the given index, or null if index is invalid
     */
    public Property getProperty(int index) {
        if (index < 0 || index >= propertyCount) {
            return null;
        }
        return properties[index];
    }

    /**
     * Gets the company name.
     *
     * @return the company name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the company name.
     *
     * @param name the company name to set
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Gets the tax ID.
     *
     * @return the tax ID
     */
    public String getTaxId() {
        return taxId;
    }

    /**
     * Sets the tax ID.
     *
     * @param taxId the tax ID to set
     */
    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    /**
     * Returns a string representation of the management company and all
     * its properties.
     *
     * @return formatted string with company and property details
     */
    @Override
    public String toString() {
        String result = "Management Company: " + name +
                         "\nTax ID: " + taxId +
                         "\nProperties:\n";

        for (int i = 0; i < propertyCount; i++) {
            result += "\n" + properties[i].toString() + "\n";
        }

        result += "\nTotal Rent: " + totalRent();
        return result;
    }
}
