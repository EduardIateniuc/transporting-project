package org.example.transporting2.views;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import org.example.transporting2.controllers.BranchEditController;
import org.example.transporting2.models.Branch;

public class BranchEditView extends Parent {
    private TextField idField;
    private TextField branchNameField;
    private TextField cityField;
    private TextField addressField;
    private TextField phoneField;
    private TextField typeOfProductField;

    private Button saveButton;

    BranchEditController branchEditController;


    public TextField getBranchNameField() {
        return branchNameField;
    }

    public void setBranchNameField(TextField branchNameField) {
        this.branchNameField = branchNameField;
    }

    public TextField getCityField() {
        return cityField;
    }

    public void setCityField(TextField cityField) {
        this.cityField = cityField;
    }

    public TextField getAddressField() {
        return addressField;
    }

    public void setAddressField(TextField addressField) {
        this.addressField = addressField;
    }

    public TextField getPhoneField() {
        return phoneField;
    }

    public void setPhoneField(TextField phoneField) {
        this.phoneField = phoneField;
    }

    public TextField getTypeOfProductField() {
        return typeOfProductField;
    }

    public void setTypeOfProductField(TextField typeOfProductField) {
        this.typeOfProductField = typeOfProductField;
    }

    public BranchEditController getBranchEditController() {
        return branchEditController;
    }

    public void setBranchEditController(BranchEditController branchEditController) {
        this.branchEditController = branchEditController;
    }

    public BranchEditView() {
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
        gridPane.setVgap(8);

        idField = new TextField();

        Label branchNameLabel = new Label("Branch Name:");
        branchNameField = new TextField();

        Label cityLabel = new Label("City:");
        cityField = new TextField();

        Label address = new Label("Address:");
        addressField = new TextField();

        Label phoneNumberLabel = new Label("Phone Number:");
        phoneField = new TextField();

        Label typeOfProduct = new Label("Type of Product:");
        typeOfProductField = new TextField();

        saveButton = new Button("Save");
        //

        gridPane.add(branchNameLabel, 0, 0);
        gridPane.add(branchNameField, 1, 0);

        gridPane.add(cityLabel, 0, 1);
        gridPane.add(cityField, 1, 1);

        gridPane.add(address, 0, 2);
        gridPane.add(addressField, 1, 2);

        gridPane.add(phoneNumberLabel, 0, 3);
        gridPane.add(phoneField, 1, 3);

        gridPane.add(typeOfProduct, 0, 4);
        gridPane.add(typeOfProductField, 1, 4);



        gridPane.add(saveButton, 1, 7);
        this.getChildren().add(gridPane);
        branchEditController = new BranchEditController(this);
    }

    public void setBranch(Branch dr) {
        idField.setText(String.valueOf(dr.getId()));
        branchNameField.setText(dr.getBranchName());
        cityField.setText(dr.getCity());
        addressField.setText(dr.getAddress());
        phoneField.setText(dr.getPhoneNumber());
        typeOfProductField.setText(dr.getTypeOfProduct());

    }

    public TextField getIdField() {
        return idField;
    }

    public Button getSaveButton() {
        return saveButton;
    }
}

