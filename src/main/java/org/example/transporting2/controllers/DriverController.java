package org.example.transporting2.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.transporting2.models.Driver;
import org.example.transporting2.models.FileSet;
import org.example.transporting2.services.DriverService;
import org.example.transporting2.views.DriverCardView;
import org.example.transporting2.views.DriverEditView;
import org.example.transporting2.views.DriverView;
import org.json.simple.parser.ParseException;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class DriverController implements Initializable {
    private MenuBar menuBar;
    @FXML
    private TableView<Driver> tableView;

    @FXML
    private MenuItem newItem;
    @FXML
    private MenuItem openItem;
    @FXML
    private MenuItem saveItem;
    @FXML
    private MenuItem exitItem;
    @FXML
    private Menu dataMenu;
    @FXML
    private MenuItem addItem;
    @FXML
    private MenuItem editItem;
    @FXML
    private MenuItem deleteItem;
    @FXML
    private Menu driversCard;
    @FXML
    private MenuItem viewCards;

    private DriverView driverView;
    private DriverService driverService;
    private static ObjectMapper objectMapper = new ObjectMapper();

    public DriverController(DriverView driverView) {
        this.driverView = driverView;
        initComponentsRefs();
        addListeners();
        driverService = new DriverService();
    }

    public DriverController() {
        driverService = new DriverService();
    }

    private void addListeners() {
        exitItem.setOnAction(e -> closeApplication());
        newItem.setOnAction(e -> clearTableView());
        openItem.setOnAction(e -> {
            try {
                readFromFile();
            } catch (IOException | ParseException ex) {
                showErrorDialog("Error reading file", ex.getMessage());
            }
        });
        saveItem.setOnAction(e -> saveToFile());
        addItem.setOnAction(e -> addInfo());
        editItem.setOnAction(e -> editInfo());
        deleteItem.setOnAction(e -> deleteInfo());
        viewCards.setOnAction(e -> viewDriverCard());
    }

    private void saveToFile() {
        try {
            driverService.saveInfo("drivers.json");
        } catch (Exception e) {
            showErrorDialog("Error saving file", "Unable to save to file: " + e.getMessage());
        }
    }



    private void deleteInfo() {
        Driver driver = tableView.getSelectionModel().getSelectedItem();
        if (driver != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation");
            alert.setHeaderText(String.format("Are you sure to delete %s?", driver.getName()));

            Optional<ButtonType> option = alert.showAndWait();
            if (option.isPresent() && option.get() == ButtonType.OK) {
                driverService.deleteInfo(driver);
                refreshTableView();
                saveToFile();
            }
        }
    }


    private void editInfo() {
        Driver driver = tableView.getSelectionModel().getSelectedItem();
        if (driver != null) {
            Stage stage = new Stage();
            stage.setTitle("Edit Driver");
            DriverEditView driverEditView = new DriverEditView();
            driverEditView.getDriverEditController().setDriverService(driverService);
            driverEditView.getDriverEditController().setMode("edit");
            driverEditView.getDriverEditController().setEtitedId(driver.getId());
            driverEditView.setDriver(driver);

            Scene scene = new Scene(driverEditView, 340, 300);
            stage.setScene(scene);
            stage.showAndWait();

            refreshTableView();
            saveToFile();
        }
    }

    private void viewDriverCard() {
        Driver driver = tableView.getSelectionModel().getSelectedItem();
        if (driver != null) {
            Stage stage = new Stage();
            stage.setTitle("Driver Card");

            DriverCardView driverCardView = new DriverCardView(driver);
            Scene scene = new Scene(driverCardView, 300, 400);
            stage.setScene(scene);
            stage.show();
        }
    }


    private void addInfo() {
        Stage stage = new Stage();
        stage.setTitle("Add New Driver");
        DriverEditView driverEditView = new DriverEditView();
        driverEditView.getDriverEditController().setDriverService(driverService);
        driverEditView.getDriverEditController().setMode("add");

        Scene scene = new Scene(driverEditView, 340, 300);
        stage.setScene(scene);
        stage.showAndWait();

        refreshTableView();
        saveToFile();
    }




    private List<Driver> readFromFile(String fileName) throws IOException {
        File file = new File(fileName);
        if (!file.exists() || file.length() == 0) {
            throw new IOException("File is empty or does not exist");
        }
        return objectMapper.readValue(file,
                objectMapper.getTypeFactory().constructCollectionType(List.class, Driver.class));
    }

    private void readFromFile() throws IOException, ParseException {
        try {
            List<Driver> driversList = readFromFile("drivers.json");
            driverService.getDrivers().clear();
            driverService.getDrivers().addAll(driversList);
            refreshTableView();
            for(Driver driver : driverService.getDrivers()) {
                System.out.println(driver.toString());
            }
        } catch (IOException e) {
            showErrorDialog("Error reading file", "Unable to read from file: " + e.getMessage());
            e.printStackTrace();
        }

        ObservableList<Driver> people = FXCollections.observableArrayList(driverService.getDrivers() );
        tableView.setItems(people);

        TableColumn<Driver, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        idColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.03));

        TableColumn<Driver, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Driver, String> addressColumn = new TableColumn<>("Address");
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        addressColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Driver, String> phoneNumberColumn = new TableColumn<>("PhoneNumber");
        phoneNumberColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        phoneNumberColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Driver, Integer> idnpColumn = new TableColumn<>("Idnp");
        idnpColumn.setCellValueFactory(new PropertyValueFactory<>("idnp"));
        idnpColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Driver, Integer> stageColumn = new TableColumn<>("Stage");
        stageColumn.setCellValueFactory(new PropertyValueFactory<>("stage"));
        stageColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Driver, String> categoryColumn = new TableColumn<>("Category");
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        categoryColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Driver, Integer> salaryColumn = new TableColumn<>("Salary");
        salaryColumn.setCellValueFactory(new PropertyValueFactory<>("salary"));
        salaryColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.2));


        tableView.getColumns().addAll(idColumn, nameColumn, addressColumn, phoneNumberColumn, idnpColumn, categoryColumn, salaryColumn);
        dataMenu.setDisable(false);
        driversCard.setDisable(false);

    }


    private void clearTableView() {
        TableColumn<Driver, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        idColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.2));

        TableColumn<Driver, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.2));

        TableColumn<Driver, String> addressColumn = new TableColumn<>("Address");
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        addressColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.2));

        TableColumn<Driver, String> phoneNumberColumn = new TableColumn<>("PhoneNumber");
        phoneNumberColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        phoneNumberColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.2));

        TableColumn<Driver, String> idnpColumn = new TableColumn<>("Idnp");
        idnpColumn.setCellValueFactory(new PropertyValueFactory<>("idnp"));
        idnpColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.2));

        TableColumn<Driver, Integer> stageColumn = new TableColumn<>("Stage");
        stageColumn.setCellValueFactory(new PropertyValueFactory<>("stage"));
        stageColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.2));

        TableColumn<Driver, String> categoryColumn = new TableColumn<>("Category");
        categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
        categoryColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.2));

        TableColumn<Driver, Integer> salaryColumn = new TableColumn<>("Salary");
        salaryColumn.setCellValueFactory(new PropertyValueFactory<>("salary"));
        salaryColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.2));

        //tableView.setMinWidth(640);

        tableView.getColumns().addAll(idColumn, nameColumn, addressColumn, phoneNumberColumn, idnpColumn, stageColumn, categoryColumn, salaryColumn);
        dataMenu.setDisable(false);
        driversCard.setDisable(false);

    }


    private void closeApplication() {
        Platform.exit();
        System.exit(0);
    }

    private void initComponentsRefs() {
        this.menuBar = driverView.getMenuBar();
        this.tableView = driverView.getTableView();
        this.newItem = driverView.getNewItem();
        this.openItem = driverView.getOpenItem();
        this.saveItem = driverView.getSaveItem();
        this.exitItem = driverView.getExitItem();
        this.addItem = driverView.getAddItem();
        this.editItem = driverView.getEditItem();
        this.deleteItem = driverView.getDeleteItem();
        this.dataMenu = driverView.getDataMenu();
        this.driversCard =driverView.getDriversCard();
        this.viewCards = driverView.getViewCards();
    }

    private void refreshTableView() {
        ObservableList<Driver> drivers = FXCollections.observableArrayList(driverService.getDrivers());
        tableView.setItems(drivers);
        tableView.refresh();
    }

    private void showErrorDialog(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
    }
}