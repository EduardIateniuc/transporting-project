package org.example.transporting2.controllers;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.transporting2.models.Branch;
import org.example.transporting2.services.BranchService;
import org.example.transporting2.views.BranchEditView;

import java.text.ParseException;

public class BranchEditController extends Parent {
    private TextField branchNameField;
    private TextField cityField;
    private TextField addressField;
    private TextField phoneField;
    private TextField typeOfProductField;

    private Button addButton;

    private BranchEditView branchEditView;
    private BranchService branchService;

    private String mode;
    private Integer editedId = null;

    public BranchEditController() {
    }

    public BranchEditController(BranchEditView branchEditView) {
        this.branchEditView = branchEditView;
        initComponentsRefs();
        addListeners();
    }

    private void addListeners() {
        addButton.setOnAction(e -> {
            try {
                clearErrorLabels();
                if (this.mode.equals("edit")) {
                    editBranch();
                } else {
                    addBranch();
                }
                ((Stage)((Node)e.getSource()).getScene().getWindow()).close();
            } catch (Exception ex) {
                showAlert("Validation Error", ex.getMessage());
            }
        });
    }

    private void editBranch() throws Exception {
        if (editedId == null) return;
        Branch branch = branchService.findBranchById(editedId, branchService.getBranches());

        String branchName = validateNotEmpty(branchNameField.getText(), "Branch Name");
        String city = validateNotEmpty(cityField.getText(), "City");
        String address = validateNotEmpty(addressField.getText(), "Address");
        String phone = validateNotEmpty(phoneField.getText(), "Phone Number");
        String type = validateNotEmpty(typeOfProductField.getText(), "Type of Product");

        branch.setBranchName(branchName);
        branch.setCity(city);
        branch.setAddress(address);
        branch.setPhoneNumber(phone);
        branch.setTypeOfProduct(type);

        branchService.editInfo(branch);
    }

    private void addBranch() throws Exception {
        String branchName = validateNotEmpty(branchNameField.getText(), "Branch Name");
        String city = validateNotEmpty(cityField.getText(), "City");
        String address = validateNotEmpty(addressField.getText(), "Address");
        String phone = validateNotEmpty(phoneField.getText(), "Phone Number");
        String type = validateNotEmpty(typeOfProductField.getText(), "Type of Product");

        int id = branchService.getBranches().isEmpty() ? 1 : branchService.getBranches().get(branchService.getBranches().size() - 1).getId() + 1;
        Branch branch = new Branch(id, branchName, city, address, phone, type);

        branchService.addInfo(branch);
    }

    private String validateNotEmpty(String value, String fieldName) throws Exception {
        if (value == null || value.trim().isEmpty()) {
            throw new Exception(fieldName + " cannot be empty");
        }
        return value;
    }

    private void clearErrorLabels() {
        // Clear error labels if any
    }

    private void initComponentsRefs() {
        this.branchNameField = branchEditView.getBranchNameField();
        this.cityField = branchEditView.getCityField();
        this.addressField = branchEditView.getAddressField();
        this.phoneField = branchEditView.getPhoneField();
        this.typeOfProductField = branchEditView.getTypeOfProductField();
        this.addButton = branchEditView.getSaveButton();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void setBranchService(BranchService branchService) {
        this.branchService = branchService;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public void setEtitedId(Integer editedId) {
        this.editedId = editedId;
    }
}
