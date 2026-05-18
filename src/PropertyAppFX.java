/*
 * Class: CMSC203
 * Instructor:
 * Description: JavaFX GUI application for managing rental properties.
 *              Allows users to add properties, view all properties,
 *              and calculate total rent using a graphical interface.
 * Due: MM/DD/YYYY
 * Platform/compiler: Java / JavaFX
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: __________
 */

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PropertyAppFX extends Application {

    private ManagementCompany company;

    private TextField nameField;
    private TextField cityField;
    private TextField rentField;
    private TextField ownerField;
    private TextArea outputArea;

    /**
     * Starts the JavaFX application and builds the GUI.
     *
     * @param primaryStage the main window of the application
     */
    @Override
    public void start(Stage primaryStage) {

        company = new ManagementCompany("Campus Realty", "123-45-6789");

        // Title label
        Label titleLabel = new Label("Property Management Application");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        // Input fields with labels in a grid
        GridPane inputGrid = new GridPane();
        inputGrid.setHgap(10);
        inputGrid.setVgap(10);
        inputGrid.setPadding(new Insets(10));

        inputGrid.add(new Label("Property Name:"), 0, 0);
        nameField = new TextField();
        inputGrid.add(nameField, 1, 0);

        inputGrid.add(new Label("City:"), 0, 1);
        cityField = new TextField();
        inputGrid.add(cityField, 1, 1);

        inputGrid.add(new Label("Rent Amount:"), 0, 2);
        rentField = new TextField();
        inputGrid.add(rentField, 1, 2);

        inputGrid.add(new Label("Owner:"), 0, 3);
        ownerField = new TextField();
        inputGrid.add(ownerField, 1, 3);

        // Buttons
        Button addButton = new Button("Add Property");
        Button showAllButton = new Button("Show All Properties");
        Button totalRentButton = new Button("Show Total Rent");

        addButton.setOnAction(e -> addProperty());
        showAllButton.setOnAction(e -> showAllProperties());
        totalRentButton.setOnAction(e -> showTotalRent());

        HBox buttonBox = new HBox(10, addButton, showAllButton, totalRentButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(10));

        // Output area
        outputArea = new TextArea();
        outputArea.setEditable(false);
        outputArea.setPrefHeight(250);

        // Layout
        VBox root = new VBox(10, titleLabel, inputGrid, buttonBox, outputArea);
        root.setPadding(new Insets(15));
        root.setAlignment(Pos.TOP_CENTER);

        Scene scene = new Scene(root, 500, 500);
        primaryStage.setTitle("Property Management");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Handles the Add Property button click. Reads input fields,
     * creates a Property, and adds it to the ManagementCompany.
     */
    private void addProperty() {
        String name = nameField.getText().trim();
        String city = cityField.getText().trim();
        String rentText = rentField.getText().trim();
        String owner = ownerField.getText().trim();

        if (name.isEmpty() || city.isEmpty() || rentText.isEmpty() || owner.isEmpty()) {
            outputArea.setText("Please fill in all fields.");
            return;
        }

        double rent;
        try {
            rent = Double.parseDouble(rentText);
        } catch (NumberFormatException e) {
            outputArea.setText("Rent amount must be a valid number.");
            return;
        }

        Property p = new Property(name, city, rent, owner);
        int result = company.addProperty(p);

        if (result == -1) {
            outputArea.setText("Cannot add property. Maximum number of properties reached.");
        } else {
            outputArea.setText("Property \"" + name + "\" added at index " + result + ".");

            // Clear input fields after successful add
            nameField.clear();
            cityField.clear();
            rentField.clear();
            ownerField.clear();
        }
    }

    /**
     * Handles the Show All Properties button click. Displays all
     * properties managed by the company.
     */
    private void showAllProperties() {
        if (company.getPropertyCount() == 0) {
            outputArea.setText("No properties have been added yet.");
        } else {
            outputArea.setText(company.toString());
        }
    }

    /**
     * Handles the Show Total Rent button click. Displays the total
     * rent of all managed properties.
     */
    private void showTotalRent() {
        outputArea.setText("Total Rent: $" + company.totalRent());
    }

    /**
     * Main method to launch the JavaFX application.
     *
     * @param args command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
}
