/*
 * Class: CMSC203
 * Instructor:
 * Description: Represents a single rental property with a name, city,
 *              rent amount, and owner. Supports default, parameterized,
 *              and copy constructors.
 * Due: MM/DD/YYYY
 * Platform/compiler: Java
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: __________
 */

public class Property {

    private String propertyName;
    private String city;
    private double rentAmount;
    private String owner;

    /**
     * Default constructor that sets all fields to default values.
     */
    public Property() {
        this.propertyName = "";
        this.city = "";
        this.rentAmount = 0.0;
        this.owner = "";
    }

    /**
     * Parameterized constructor that sets all fields.
     *
     * @param propertyName the name of the property
     * @param city         the city where the property is located
     * @param rentAmount   the monthly rent amount
     * @param owner        the owner of the property
     */
    public Property(String propertyName, String city, double rentAmount, String owner) {
        this.propertyName = propertyName;
        this.city = city;
        this.rentAmount = rentAmount;
        this.owner = owner;
    }

    /**
     * Copy constructor that creates a new Property by copying another.
     *
     * @param other the Property object to copy
     */
    public Property(Property other) {
        this.propertyName = other.propertyName;
        this.city = other.city;
        this.rentAmount = other.rentAmount;
        this.owner = other.owner;
    }

    /**
     * Gets the property name.
     *
     * @return the property name
     */
    public String getPropertyName() {
        return propertyName;
    }

    /**
     * Sets the property name.
     *
     * @param propertyName the property name to set
     */
    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    /**
     * Gets the city.
     *
     * @return the city
     */
    public String getCity() {
        return city;
    }

    /**
     * Sets the city.
     *
     * @param city the city to set
     */
    public void setCity(String city) {
        this.city = city;
    }

    /**
     * Gets the rent amount.
     *
     * @return the rent amount
     */
    public double getRentAmount() {
        return rentAmount;
    }

    /**
     * Sets the rent amount.
     *
     * @param rentAmount the rent amount to set
     */
    public void setRentAmount(double rentAmount) {
        this.rentAmount = rentAmount;
    }

    /**
     * Gets the owner.
     *
     * @return the owner
     */
    public String getOwner() {
        return owner;
    }

    /**
     * Sets the owner.
     *
     * @param owner the owner to set
     */
    public void setOwner(String owner) {
        this.owner = owner;
    }

    /**
     * Returns a string representation of the property.
     *
     * @return formatted string with property details
     */
    @Override
    public String toString() {
        return "Property Name: " + propertyName +
               "\n   City: " + city +
               "\n   Owner: " + owner +
               "\n   Rent Amount: " + rentAmount;
    }
}
