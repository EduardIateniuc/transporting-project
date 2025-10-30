package org.example.transporting2.controllers;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.transporting2.models.Driver;
import org.example.transporting2.services.DriverService;
import org.example.transporting2.views.DriverEditView;

public class DriverEditController extends Parent {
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

    private DriverEditView driverEditView;
    private DriverService driverService;

    private String mode;
    private Integer editedId = null;

    public DriverEditController() {
    }

    public DriverEditController(DriverEditView driverEditView) {
        this.driverEditView = driverEditView;
        initComponentsRefs();
        addListeners();
    }

    private void addListeners() {
        addButton.setOnAction(e -> {
            try {
                clearErrorLabels();
                if (this.mode.equals("edit")) {
                    editDriver();
                } else {
                    addDriver();
                }
                ((Stage)((Node)e.getSource()).getScene().getWindow()).close();
            } catch (Exception ex) {
                showAlert("Validation Error", ex.getMessage());
            }
        });
    }

    private void editDriver() throws Exception {
        if (editedId == null) return;
        Driver dr = DriverService.findDriverById(editedId, driverService.getDrivers());

        String driverName = validateName(driverNameField.getText());
        String address = validateAddress(addressField.getText());
        String phone = validatePhone(phoneField.getText());
        String idnp = validateIdnp(idnpField.getText());
        int stage = validateStage(stageField.getText());
        String category = validateCategory(categoryField.getText());
        int salary = validateSalary(salaryField.getText());

        dr.setName(driverName);
        dr.setAddress(address);
        dr.setPhoneNumber(phone);
        dr.setIdnp(idnp);
        dr.setStage(stage);
        dr.setCategory(category);
        dr.setSalary(salary);

        driverService.editInfo(dr);
    }

    private void addDriver() throws Exception {
        String driverName = validateName(driverNameField.getText());
        String address = validateAddress(addressField.getText());
        String phone = validatePhone(phoneField.getText());
        String idnp = validateIdnp(idnpField.getText());
        int stage = validateStage(stageField.getText());
        String category = validateCategory(categoryField.getText());
        int salary = validateSalary(salaryField.getText());

        int id = driverService.getDrivers().isEmpty() ? 1 : driverService.getDrivers().get(driverService.getDrivers().size() - 1).getId() + 1;
        Driver driver = new Driver(id, driverName, address, phone, idnp, stage, category, salary);

        driverService.addInfo(driver);
    }

    private String validateName(String name) throws Exception {
        if (name == null || name.trim().isEmpty()) {
            nameErrorLabel.setText("Name cannot be empty");
            throw new Exception("Name cannot be empty");
        }
        return name;
    }

    private String validateAddress(String address) throws Exception {
        if (address == null || address.trim().isEmpty()) {
            addressErrorLabel.setText("Address cannot be empty");
            throw new Exception("Address cannot be empty");
        }
        return address;
    }

    private String validatePhone(String phone) throws Exception {
        if (phone == null || !phone.matches("\\d{10,15}")) {
            phoneErrorLabel.setText("Phone number must be 10 to 15 digits long");
            throw new Exception("Phone number must be 10 to 15 digits long");
        }
        return phone;
    }

    private String validateIdnp(String idnp) throws Exception {
        if (idnp == null || !idnp.matches("\\d{13}")) {
            idnpErrorLabel.setText("IDNP must be 13 digits long");
            throw new Exception("IDNP must be 13 digits long");
        }
        return idnp;
    }

    private int validateStage(String stage) throws Exception {
        try {
            int value = Integer.parseInt(stage);
            if (value < 0) {
                stageErrorLabel.setText("Stage must be a positive number");
                throw new Exception("Stage must be a positive number");
            }
            return value;
        } catch (NumberFormatException e) {
            stageErrorLabel.setText("Stage must be a valid number");
            throw new Exception("Stage must be a valid number");
        }
    }

    private String validateCategory(String category) throws Exception {
        if (category == null || category.trim().isEmpty()) {
            categoryErrorLabel.setText("Category cannot be empty");
            throw new Exception("Category cannot be empty");
        }
        return category;
    }

    private int validateSalary(String salary) throws Exception {
        try {
            int value = Integer.parseInt(salary);
            if (value < 0) {
                salaryErrorLabel.setText("Salary must be a positive number");
                throw new Exception("Salary must be a positive number");
            }
            return value;
        } catch (NumberFormatException e) {
            salaryErrorLabel.setText("Salary must be a valid number");
            throw new Exception("Salary must be a valid number");
        }
    }

    private void clearErrorLabels() {
        nameErrorLabel.setText("");
        addressErrorLabel.setText("");
        phoneErrorLabel.setText("");
        idnpErrorLabel.setText("");
        stageErrorLabel.setText("");
        categoryErrorLabel.setText("");
        salaryErrorLabel.setText("");
    }

    private void initComponentsRefs() {
        this.driverNameField = driverEditView.getDriverNameField();
        this.addressField = driverEditView.getAddressField();
        this.phoneField = driverEditView.getPhoneField();
        this.idnpField = driverEditView.getIdnpField();
        this.stageField = driverEditView.getStageField();
        this.categoryField = driverEditView.getCategoryField();
        this.salaryField = driverEditView.getSalaryField();
        this.addButton = driverEditView.getAddButton();

        this.nameErrorLabel = driverEditView.getNameErrorLabel();
        this.addressErrorLabel = driverEditView.getAddressErrorLabel();
        this.phoneErrorLabel = driverEditView.getPhoneErrorLabel();
        this.idnpErrorLabel = driverEditView.getIdnpErrorLabel();
        this.stageErrorLabel = driverEditView.getStageErrorLabel();
        this.categoryErrorLabel = driverEditView.getCategoryErrorLabel();
        this.salaryErrorLabel = driverEditView.getSalaryErrorLabel();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void setDriverService(DriverService driverService) {
        this.driverService = driverService;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public void setEditedId(Integer editedId) {
        this.editedId = editedId;
    }

    public void setEtitedId(Integer etitedId) {
        this.editedId = etitedId;
    }
}
