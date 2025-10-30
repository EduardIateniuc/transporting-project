package org.example.transporting2.views;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import org.example.transporting2.controllers.ContractEditController;
import org.example.transporting2.models.Contract;
import org.example.transporting2.services.ContractService;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ContractEditView extends Parent {
    private TextField nrContractField;
    private ComboBox<String> clientComboBox;
    private ComboBox<String> driverComboBox;
    private ComboBox<String> routeComboBox;
    private ComboBox<String> branchComboBox;
    private DatePicker dateOfDeparture;
    private DatePicker dateOfArrival;
    private TextField pricePerKm;
    private Button addButton;
    private ContractEditController contractEditController;

    public ContractEditView() {
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
        gridPane.setVgap(8);

        Label nrContractLabel = new Label("Nr Contract:");
        nrContractField = new TextField();

        Label clientLabel = new Label("Clients:");
        clientComboBox = new ComboBox<>();

        Label driverLabel = new Label("Driver:");
        driverComboBox = new ComboBox<>();

        Label routeLabel = new Label("Route:");
        routeComboBox = new ComboBox<>();

        Label branchLabel = new Label("Branch:");
        branchComboBox = new ComboBox<>();

        Label dateOfDepartureLabel = new Label("Date of Departure:");
        dateOfDeparture = new DatePicker();

        Label dateOfArrivalLabel = new Label("Date of Arrival:");
        dateOfArrival = new DatePicker();

        Label priceLabel = new Label("Price:");
        pricePerKm = new TextField();

        addButton = new Button("Save");

        gridPane.add(nrContractLabel, 0, 0);
        gridPane.add(nrContractField, 1, 0);

        gridPane.add(clientLabel, 0, 1);
        gridPane.add(clientComboBox, 1, 1);

        gridPane.add(driverLabel, 0, 2);
        gridPane.add(driverComboBox, 1, 2);

        gridPane.add(routeLabel, 0, 3);
        gridPane.add(routeComboBox, 1, 3);

        gridPane.add(branchLabel, 0, 4);
        gridPane.add(branchComboBox, 1, 4);

        gridPane.add(dateOfDepartureLabel, 0, 5);
        gridPane.add(dateOfDeparture, 1, 5);

        gridPane.add(dateOfArrivalLabel, 0, 6);
        gridPane.add(dateOfArrival, 1, 6);

        gridPane.add(priceLabel, 0, 7);
        gridPane.add(pricePerKm, 1, 7);

        gridPane.add(addButton, 1, 8);
        this.getChildren().add(gridPane);

        contractEditController = new ContractEditController(this);
    }

    public ContractEditController getContractEditController() {
        return contractEditController;
    }

    public TextField getNrContractField() {
        return nrContractField;
    }

    public ComboBox<String> getClientComboBox() {
        return clientComboBox;
    }

    public ComboBox<String> getDriverComboBox() {
        return driverComboBox;
    }

    public ComboBox<String> getRouteComboBox() {
        return routeComboBox;
    }

    public ComboBox<String> getBranchComboBox() {
        return branchComboBox;
    }

    public DatePicker getDateOfDeparture() {
        return dateOfDeparture;
    }

    public DatePicker getDateOfArrival() {
        return dateOfArrival;
    }

    public TextField getPricePerKm() {
        return pricePerKm;
    }

    public Button getAddButton() {
        return addButton;
    }

    public void setContract(Contract ct) {
        nrContractField.setText(Integer.toString(ct.getNrContract()));
        clientComboBox.getSelectionModel().select(ct.getClient().getName());
        driverComboBox.getSelectionModel().select(ct.getDriver().getName());
        routeComboBox.getSelectionModel().select(ct.getRoute().getName());
        branchComboBox.getSelectionModel().select(ct.getBranch().getBranchName());
        pricePerKm.setText(Integer.toString(ct.getPricePerKm()));

        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        String strDate = formatter.format(ct.getDateOfDeparture());
        try {
            dateOfDeparture.setValue(LOCAL_DATE(strDate));
        } catch (NullPointerException e) {}

        String strDate2 = formatter.format(ct.getDateOfArrival());
        try {
            dateOfArrival.setValue(LOCAL_DATE(strDate2));
        } catch (NullPointerException e) {}
    }

    public static final LocalDate LOCAL_DATE(String dateString) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate localDate = LocalDate.parse(dateString, formatter);
        return localDate;
    }
}
