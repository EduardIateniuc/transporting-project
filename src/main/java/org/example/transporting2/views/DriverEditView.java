package org.example.transporting2.views;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import org.example.transporting2.controllers.DriverEditController;
import org.example.transporting2.models.Driver;

public class DriverEditView extends Parent {
    private TextField idField;
    private TextField driverNameField;
    private TextField addressField;
    private TextField phoneField;
    private TextField idnpField;
    private TextField stageField;
    private TextField categoryField;
    private TextField salaryField;
    private Button addButton;

    private Label nameErrorLabel;
    private Label addressErrorLabel;
    private Label phoneErrorLabel;
    private Label idnpErrorLabel;
    private Label stageErrorLabel;
    private Label categoryErrorLabel;
    private Label salaryErrorLabel;

    private DriverEditController driverEditController;

    public DriverEditView() {
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
        gridPane.setVgap(8);

        idField = new TextField();

        Label driverNameLabel = new Label("Driver Name:");
        driverNameField = new TextField();
        nameErrorLabel = new Label();

        Label addressLabel = new Label("Address:");
        addressField = new TextField();
        addressErrorLabel = new Label();

        Label phoneNumberLabel = new Label("Phone Number:");
        phoneField = new TextField();
        phoneErrorLabel = new Label();

        Label idnpLabel = new Label("IDNP:");
        idnpField = new TextField();
        idnpErrorLabel = new Label();

        Label stageLabel = new Label("Stage of work:");
        stageField = new TextField();
        stageErrorLabel = new Label();

        Label categoryLabel = new Label("Category:");
        categoryField = new TextField();
        categoryErrorLabel = new Label();

        Label salaryLabel = new Label("Salary:");
        salaryField = new TextField();
        salaryErrorLabel = new Label();

        addButton = new Button("Save");

        gridPane.add(driverNameLabel, 0, 0);
        gridPane.add(driverNameField, 1, 0);

        gridPane.add(addressLabel, 0, 1);
        gridPane.add(addressField, 1, 1);


        gridPane.add(phoneNumberLabel, 0, 2);
        gridPane.add(phoneField, 1, 2);

        gridPane.add(idnpLabel, 0, 3);
        gridPane.add(idnpField, 1, 3);


        gridPane.add(stageLabel, 0, 4);
        gridPane.add(stageField, 1, 4);

        gridPane.add(categoryLabel, 0, 5);
        gridPane.add(categoryField, 1, 5);

        gridPane.add(salaryLabel, 0, 6);
        gridPane.add(salaryField, 1, 6);


        gridPane.add(addButton, 1, 8);

        this.getChildren().add(gridPane);
        driverEditController = new DriverEditController(this);
    }

    public TextField getIdField() {
        return idField;
    }

    public TextField getDriverNameField() {
        return driverNameField;
    }

    public TextField getAddressField() {
        return addressField;
    }

    public TextField getPhoneField() {
        return phoneField;
    }

    public TextField getIdnpField() {
        return idnpField;
    }

    public TextField getStageField() {
        return stageField;
    }

    public TextField getCategoryField() {
        return categoryField;
    }

    public TextField getSalaryField() {
        return salaryField;
    }

    public Button getAddButton() {
        return addButton;
    }

    public DriverEditController getDriverEditController() {
        return driverEditController;
    }

    public void setDriver(Driver dr) {
        idField.setText(String.valueOf(dr.getId()));
        driverNameField.setText(dr.getName());
        addressField.setText(dr.getAddress());
        phoneField.setText(dr.getPhoneNumber());
        idnpField.setText(String.valueOf(dr.getIdnp()));
        stageField.setText(String.valueOf(dr.getStage()));
        categoryField.setText(dr.getCategory());
        salaryField.setText(String.valueOf(dr.getSalary()));
    }

    public Label getNameErrorLabel() {
        return nameErrorLabel;
    }

    public Label getAddressErrorLabel() {
        return addressErrorLabel;
    }

    public Label getPhoneErrorLabel() {
        return phoneErrorLabel;
    }


    public Label getIdnpErrorLabel() {
        return idnpErrorLabel;
    }

    public Label getStageErrorLabel() {
        return stageErrorLabel;
    }

    public Label getCategoryErrorLabel() {
        return categoryErrorLabel;
    }

    public Label getSalaryErrorLabel() {
        return salaryErrorLabel;
    }
}
