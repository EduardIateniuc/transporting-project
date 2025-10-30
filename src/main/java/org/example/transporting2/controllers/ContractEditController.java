package org.example.transporting2.controllers;

import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.transporting2.models.*;
import org.example.transporting2.services.ContractService;
import org.example.transporting2.views.ContractEditView;

import java.text.ParseException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;

public class ContractEditController {
    private TextField nrContractField;
    private ComboBox<String> clientComboBox;
    private ComboBox<String> driverComboBox;
    private ComboBox<String> routeComboBox;
    private ComboBox<String> branchComboBox;
    private DatePicker dateOfDeparture;
    private DatePicker dateOfArrival;
    private TextField pricePerKm;
    private Button addButton;

    private String mode = "add";
    private Integer editedNr = null;

    private ContractEditView contractEditView;
    private ContractService contractService;

    public ContractEditController(ContractEditView contractEditView) {
        this.contractEditView = contractEditView;
        initComponentsRefs();
        addListeners();
    }

    private void addListeners() {
        addButton.setOnAction(e -> {
            try {
                if (this.mode.equals("edit")) {
                    editContract();
                } else {
                    addContract();
                }
                ((Stage) ((Node) e.getSource()).getScene().getWindow()).close();
            } catch (Exception ex) {
                showAlert("Validation Error", ex.getMessage());
            }
        });
    }

    private void addContract() throws Exception {
        String nrContractText = nrContractField.getText();
        if (nrContractText.isEmpty()) {
            throw new Exception("Contract Number cannot be empty");
        }

        int n = contractService.getContracts().size();
        int nrContract = (n > 0) ? contractService.getContracts().get(n - 1).getNrContract() + 1 : 1;

        int personIndex = clientComboBox.getSelectionModel().getSelectedIndex();
        if (personIndex == -1) {
            throw new Exception("Please select a Client");
        }
        Client client = contractService.getClients().get(personIndex);

        LocalDate localDateOfDeparture = dateOfDeparture.getValue();
        if (localDateOfDeparture == null) {
            throw new Exception("Please select Date of Departure");
        }
        Date dateOfDeparture = Date.from(localDateOfDeparture.atStartOfDay(ZoneId.systemDefault()).toInstant());

        LocalDate localDateOfArrival = dateOfArrival.getValue();
        if (localDateOfArrival == null) {
            throw new Exception("Please select Date of Arrival");
        }
        Date dateOfArrival = Date.from(localDateOfArrival.atStartOfDay(ZoneId.systemDefault()).toInstant());

        int branchIndex = branchComboBox.getSelectionModel().getSelectedIndex();
        if (branchIndex == -1) {
            throw new Exception("Please select a Branch");
        }
        Branch branch = contractService.getBranches().get(branchIndex);

        int routeIndex = routeComboBox.getSelectionModel().getSelectedIndex();
        if (routeIndex == -1) {
            throw new Exception("Please select a Route");
        }
        Route route = contractService.getRoutes().get(routeIndex);

        int driverIndex = driverComboBox.getSelectionModel().getSelectedIndex();
        if (driverIndex == -1) {
            throw new Exception("Please select a Driver");
        }
        Driver driver = contractService.getDrivers().get(driverIndex);

        int pricePerKmValue;
        try {
            pricePerKmValue = Integer.parseInt(pricePerKm.getText());
        } catch (NumberFormatException e) {
            throw new Exception("Invalid Price Per Km");
        }

        Contract ct = new Contract(nrContract, client, driver, route, branch, dateOfDeparture, dateOfArrival, pricePerKmValue);
        contractService.addInfo(ct);
    }

    private void editContract() throws Exception {
        if (editedNr == null) return;

        Contract ct = contractService.findContractByNr(editedNr, contractService.getContracts());
        if (ct == null) {
            throw new Exception("Contract not found");
        }

        int personIndex = clientComboBox.getSelectionModel().getSelectedIndex();
        if (personIndex == -1) {
            throw new Exception("Please select a Client");
        }
        Client client = contractService.getClients().get(personIndex);
        ct.setClient(client);

        LocalDate localDateOfDeparture = dateOfDeparture.getValue();
        if (localDateOfDeparture == null) {
            throw new Exception("Please select Date of Departure");
        }
        Date dateOfDeparture = Date.from(localDateOfDeparture.atStartOfDay(ZoneId.systemDefault()).toInstant());
        ct.setDateOfDeparture(dateOfDeparture);

        LocalDate localDateOfArrival = dateOfArrival.getValue();
        if (localDateOfArrival == null) {
            throw new Exception("Please select Date of Arrival");
        }
        Date dateOfArrival = Date.from(localDateOfArrival.atStartOfDay(ZoneId.systemDefault()).toInstant());
        ct.setDateOfArrival(dateOfArrival);

        int branchIndex = branchComboBox.getSelectionModel().getSelectedIndex();
        if (branchIndex == -1) {
            throw new Exception("Please select a Branch");
        }
        Branch branch = contractService.getBranches().get(branchIndex);
        ct.setBranch(branch);

        int routeIndex = routeComboBox.getSelectionModel().getSelectedIndex();
        if (routeIndex == -1) {
            throw new Exception("Please select a Route");
        }
        Route route = contractService.getRoutes().get(routeIndex);
        ct.setRoute(route);

        int driverIndex = driverComboBox.getSelectionModel().getSelectedIndex();
        if (driverIndex == -1) {
            throw new Exception("Please select a Driver");
        }
        Driver driver = contractService.getDrivers().get(driverIndex);
        ct.setDriver(driver);

        int pricePerKmValue;
        try {
            pricePerKmValue = Integer.parseInt(pricePerKm.getText());
        } catch (NumberFormatException e) {
            throw new Exception("Invalid Price Per Km");
        }
        ct.setPricePerKm(pricePerKmValue);

        contractService.editInfo(ct);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void initComponentsRefs() {
        nrContractField = contractEditView.getNrContractField();
        clientComboBox = contractEditView.getClientComboBox();
        driverComboBox = contractEditView.getDriverComboBox();
        routeComboBox = contractEditView.getRouteComboBox();
        branchComboBox = contractEditView.getBranchComboBox();
        dateOfDeparture = contractEditView.getDateOfDeparture();
        dateOfArrival = contractEditView.getDateOfArrival();
        pricePerKm = contractEditView.getPricePerKm();
        addButton = contractEditView.getAddButton();
    }

    public void setContractService(ContractService contractService) {
        this.contractService = contractService;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public void setEditedNr(int nrContract) {
        this.editedNr = nrContract;
    }


public void fillComboBox() {
        ArrayList<String> clients = new ArrayList<>();
        for (Client c : contractService.getClients())
            clients.add(c.getName());
        clientComboBox.getItems().setAll(clients);

        ArrayList<String> branchList = new ArrayList<>();
        for (Branch br : contractService.getBranches())
            branchList.add(br.getBranchName());
        branchComboBox.getItems().setAll(branchList);

        ArrayList<String> drivers = new ArrayList<>();
        for (Driver ag : contractService.getDrivers())
            drivers.add(ag.getName());
        driverComboBox.getItems().setAll(drivers);

        ArrayList<String> routes = new ArrayList<>();
        for (Route ag : contractService.getRoutes())
            routes.add(ag.getName());
        routeComboBox.getItems().setAll(routes);
    }

    public void setContractToEdit(Contract contractToEdit) {
        if (contractToEdit != null) {
            nrContractField.setText(String.valueOf(contractToEdit.getNrContract()));
            clientComboBox.setValue(contractToEdit.getClient().getName());
            driverComboBox.setValue(contractToEdit.getDriver().getName());
            routeComboBox.setValue(contractToEdit.getRoute().getName());
            branchComboBox.setValue(contractToEdit.getBranch().getBranchName());
            dateOfDeparture.setValue(convertToLocalDateViaInstant(contractToEdit.getDateOfDeparture()));
            dateOfArrival.setValue(convertToLocalDateViaInstant(contractToEdit.getDateOfArrival()));
            pricePerKm.setText(String.valueOf(contractToEdit.getPricePerKm()));
        }
    }

    private LocalDate convertToLocalDateViaInstant(Date dateToConvert) {
        return dateToConvert.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();
    }
}
