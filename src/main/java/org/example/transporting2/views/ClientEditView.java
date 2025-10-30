package org.example.transporting2.views;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import org.example.transporting2.controllers.ClientEditController;
import org.example.transporting2.controllers.DriverEditController;
import org.example.transporting2.models.Client;
import org.example.transporting2.models.Driver;

public class ClientEditView extends Parent {
    public ClientEditController getClientEditController;
    private TextField idField;
    private TextField clientNameField;
    private TextField addressField;
    private TextField phoneField;
    private TextField idnpField;
    private TextField companyNameField;
    private TextField emailField;
    private Button addButton;

    ClientEditController clientEditController;



    public TextField getIdField() {
        return idField;
    }

    public TextField getDriverNameField() {
        return clientNameField;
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

    public TextField getClientNameField() {
        return clientNameField;
    }

    public TextField getCompanyNameField() {
        return companyNameField;
    }

    public TextField getEmailField() {
        return emailField;
    }

    public Button getAddButton() {
        return addButton;
    }

    public ClientEditController getClientEditController() {
        return clientEditController;
    }

    public ClientEditView() {
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
        gridPane.setVgap(8);

        idField = new TextField();

        Label clientNameLabel = new Label("Client Name:");
        clientNameField = new TextField();

        Label address = new Label("Address:");
        addressField = new TextField();

        Label phoneNumberLabel = new Label("Phone Number:");
        phoneField = new TextField();

        Label idnpLabel = new Label("IDNP:");
        idnpField = new TextField();

        Label companyNameLabel = new Label("Company Name:");
        companyNameField = new TextField();

        Label emailLabel = new Label("Email:");
        emailField = new TextField();


        addButton = new Button("Save");
        //

        gridPane.add(clientNameLabel, 0, 0);
        gridPane.add(clientNameField, 1, 0);

        gridPane.add(address, 0, 1);
        gridPane.add(addressField, 1, 1);

        gridPane.add(phoneNumberLabel, 0, 2);
        gridPane.add(phoneField, 1, 2);

        gridPane.add(idnpLabel, 0, 3);
        gridPane.add(idnpField, 1, 3);

        gridPane.add(companyNameLabel, 0, 4);
        gridPane.add(companyNameField, 1, 4);

        gridPane.add(emailLabel, 0, 5);
        gridPane.add(emailField, 1, 5);

        gridPane.add(addButton, 1, 6);
        this.getChildren().add(gridPane);
        clientEditController = new ClientEditController(this);
    }

    public void setClient(Client cl) {
        idField.setText(String.valueOf(cl.getId()));
        clientNameField.setText(cl.getName());
        addressField.setText(cl.getAddress());
        phoneField.setText(cl.getPhoneNumber());
        idnpField.setText(String.valueOf(cl.getIdnp()));
        companyNameField.setText(cl.getCompanyName());
        emailField.setText(cl.getEmail());
    }
}

