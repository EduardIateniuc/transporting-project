package org.example.transporting2.controllers;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.transporting2.models.Client;
import org.example.transporting2.models.Driver;
import org.example.transporting2.services.ClientService;
import org.example.transporting2.services.DriverService;
import org.example.transporting2.views.ClientEditView;
import org.example.transporting2.views.DriverEditView;

import java.text.ParseException;

public class ClientEditController extends Parent {
    private TextField clientNameField;
    private TextField addressField;
    private TextField phoneField;
    private TextField idnpField;
    private TextField companyNameField;
    private TextField emailField;

    private Button addButton;

    public ClientEditView clientEditView;
    public ClientService clientService;

    private String mode;
    private Integer etitedId = null;

    public ClientEditController() {
    }

    public ClientEditController(ClientEditView clientEditView) {
        this.clientEditView = clientEditView;
        initComponentsRefs();
        addListeners();
    }

    private void addListeners() {
        addButton.setOnAction(e -> {
            try {
                if (this.mode.equals("edit")) {
                    editClient();
                } else {
                    addClient();
                }
                ((Stage)((Node)e.getSource()).getScene().getWindow()).close();
            } catch (Exception ex) {
                showAlert("Validation Error", ex.getMessage());
            }
        });
    }

    private void editClient() throws Exception {
        if (etitedId == null) return;
        Client cl = clientService.findClientById(etitedId, clientService.getClients());

        String clientName = validateClientName(clientNameField.getText());
        String address = validateAddress(addressField.getText());
        String phone = validatePhone(phoneField.getText());
        String idnp = validateIdnp(idnpField.getText());
        String companyName = validateCompanyName(companyNameField.getText());
        String email = validateEmail(emailField.getText());

        cl.setAddress(address);
        cl.setPhoneNumber(phone);
        cl.setIdnp(idnp);
        cl.setName(clientName);
        cl.setCompanyName(companyName);
        cl.setEmail(email);

        clientService.editInfo(cl);
    }

    private void addClient() throws Exception {
        String clientName = validateClientName(clientNameField.getText());
        String address = validateAddress(addressField.getText());
        String phone = validatePhone(phoneField.getText());
        String idnp = validateIdnp(idnpField.getText());
        String companyName = validateCompanyName(companyNameField.getText());
        String email = validateEmail(emailField.getText());

        int id = clientService.getClients().isEmpty() ? 1 : clientService.getClients().get(clientService.getClients().size() - 1).getId() + 1;
        Client client = new Client(id, clientName, address, phone, idnp, companyName, email);

        clientService.addInfo(client);
    }

    private String validateClientName(String name) throws Exception {
        if (name == null || name.trim().isEmpty()) {
            throw new Exception("Client Name cannot be empty");
        }
        return name;
    }

    private String validateAddress(String address) throws Exception {
        if (address == null || address.trim().isEmpty()) {
            throw new Exception("Address cannot be empty");
        }
        return address;
    }

    private String validatePhone(String phone) throws Exception {
        if (phone == null || !phone.matches("\\d{10,15}")) {
            throw new Exception("Phone number must be 10 to 15 digits long");
        }
        return phone;
    }

    private String validateIdnp(String idnp) throws Exception {
        if (idnp == null || !idnp.matches("\\d{13}")) {
            throw new Exception("IDNP must be 13 digits long");
        }
        return idnp;
    }

    private String validateCompanyName(String companyName) throws Exception {
        if (companyName == null || companyName.trim().isEmpty()) {
            throw new Exception("Company Name cannot be empty");
        }
        return companyName;
    }

    private String validateEmail(String email) throws Exception {
        if (email == null || !email.matches("^[\\w-_.+]*[\\w-_.]@([\\w]+\\.)+[\\w]+[\\w]$")) {
            throw new Exception("Invalid Email");
        }
        return email;
    }



    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    private void initComponentsRefs() {
        this.clientNameField = clientEditView.getClientNameField();
        this.addressField = clientEditView.getAddressField();
        this.phoneField = clientEditView.getPhoneField();
        this.idnpField = clientEditView.getIdnpField();
        this.companyNameField = clientEditView.getCompanyNameField();
        this.emailField = clientEditView.getEmailField();
        this.addButton = clientEditView.getAddButton();
    }

    public void setClientService(ClientService clientService) {
        this.clientService = clientService;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public void setEtitedId(Integer etitedId) {
        this.etitedId = etitedId;
    }

}

