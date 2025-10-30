package org.example.transporting2.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.transporting2.models.Driver;
import org.example.transporting2.models.Route;
import org.example.transporting2.services.RouteService;
import org.example.transporting2.views.DriverCardView;
import org.example.transporting2.views.RouteEditView;
import org.example.transporting2.views.RouteView;
import org.json.simple.parser.ParseException;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.stream.Collectors;

public class RouteController implements Initializable {
    private MenuBar menuBar;
    @FXML
    private TableView<Route> tableView;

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




    private RouteView routeView;
    private RouteService routeService;
    private static ObjectMapper objectMapper = new ObjectMapper();

    @FXML
    private ComboBox<String> cargoTypeComboBox;

    public void setCargoTypeComboBox(ComboBox<String> cargoTypeComboBox) {
        this.cargoTypeComboBox = cargoTypeComboBox;
        setupFiltering(); // Вызов метода setupFiltering после установки ComboBox
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        routeService = new RouteService();
        try {
            readFromFile();
        } catch (IOException | ParseException e) {
            showErrorDialog("Error", "Failed to load data: " + e.getMessage());
        }
    }

    private void setupFiltering() {
        Set<String> cargoTypes = Set.of("electronics", "furniture", "automobiles", "fruits");
        cargoTypeComboBox.getItems().addAll(cargoTypes);
        cargoTypeComboBox.setOnAction(event -> filterRoutes(cargoTypeComboBox.getValue()));
    }

    private void filterRoutes(String cargoType) {
        ObservableList<Route> filteredRoutes = FXCollections.observableArrayList(
                routeService.getRoutes().stream()
                        .filter(route -> route.getTypeOfCargo().equalsIgnoreCase(cargoType))
                        .collect(Collectors.toList())
        );

        tableView.setItems(filteredRoutes);
    }



    public RouteController(RouteView routeView) {
        this.routeView = routeView;
        initComponentsRefs();
        addListeners();
        routeService = new RouteService();
    }

    public RouteController() {
        routeService = new RouteService();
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
    }

    private void saveToFile() {
        try {
            routeService.saveInfo("routes.json");
        } catch (Exception e) {
            showErrorDialog("Error saving file", "Unable to save to file: " + e.getMessage());
        }
    }



    private void deleteInfo() {
        Route route = tableView.getSelectionModel().getSelectedItem();
        if (route != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation");
            alert.setHeaderText(String.format("Are you sure to delete %s?", route.getName()));

            Optional<ButtonType> option = alert.showAndWait();
            if (option.isPresent() && option.get() == ButtonType.OK) {
                routeService.deleteInfo(route);
                refreshTableView();
                saveToFile();
            }
        }
    }


    private void editInfo() {
        Route route = tableView.getSelectionModel().getSelectedItem();
        if (route != null) {
            Stage stage = new Stage();
            stage.setTitle("Edit Driver");
            RouteEditView routeEditView = new RouteEditView();
            routeEditView.getRouteEditController().setRouteService(routeService);
            routeEditView.getRouteEditController().setMode("edit");
            routeEditView.getRouteEditController().setEtitedId(route.getId());
            routeEditView.setRoute(route);

            Scene scene = new Scene(routeEditView, 340, 300);
            // В вашем классе приложения, где инициализируется сцена и загружаются стили

            stage.setScene(scene);
            stage.showAndWait();

            refreshTableView();
            saveToFile();
        }
    }

    


    private void addInfo() {
        Stage stage = new Stage();
        stage.setTitle("Add New Route");
        RouteEditView routeEditView = new RouteEditView();
        routeEditView.getRouteEditController().setRouteService(routeService);
        routeEditView.getRouteEditController().setMode("add");

        Scene scene = new Scene(routeEditView, 340, 300);
        stage.setScene(scene);
        stage.showAndWait();

        ObservableList<Route> routes = FXCollections.observableArrayList(routeService.getRoutes() );
        tableView.getItems().clear();
        tableView.setItems(routes);

        refreshTableView();
        saveToFile();
    }





    public List<Route> readFromFile(String fileName) throws IOException {
        File file = new File(fileName);
        if (!file.exists() || file.length() == 0) {
            throw new IOException("File is empty or does not exist");
        }
        return objectMapper.readValue(file,
                objectMapper.getTypeFactory().constructCollectionType(List.class, Route.class));
    }

    private void readFromFile() throws IOException, ParseException {
        try {
            List<Route> routesList = readFromFile("routes.json");
            routeService.getRoutes().clear();
            routeService.getRoutes().addAll(routesList);
            refreshTableView();
            for(Route route : routeService.getRoutes()) {
                System.out.println(route.toString());
            }
        } catch (IOException e) {
            showErrorDialog("Error reading file", "Unable to read from file: " + e.getMessage());
            e.printStackTrace();
        }

        ObservableList<Route> routes = FXCollections.observableArrayList(routeService.getRoutes() );
        tableView.setItems(routes);

        TableColumn<Route, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        idColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.03));

        TableColumn<Route, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.1));

        TableColumn<Route, String> countryFrom = new TableColumn<>("Countries from");
        countryFrom.setCellValueFactory(new PropertyValueFactory<>("countryFrom"));
        countryFrom.prefWidthProperty().bind(tableView.widthProperty().multiply(0.1));

        TableColumn<Route, String> countryTo = new TableColumn<>("Countries to");
        countryTo.setCellValueFactory(new PropertyValueFactory<>("countryTo"));
        countryTo.prefWidthProperty().bind(tableView.widthProperty().multiply(0.1));

        TableColumn<Route, String> typeOfCargo = new TableColumn<>("Type of cargo");
        typeOfCargo.setCellValueFactory(new PropertyValueFactory<>("typeOfCargo"));
        typeOfCargo.prefWidthProperty().bind(tableView.widthProperty().multiply(0.1));

        TableColumn<Route, Integer> cargoWeight = new TableColumn<>("Weight of cargos (tons)");
        cargoWeight.setCellValueFactory(new PropertyValueFactory<>("cargoWeight"));
        cargoWeight.prefWidthProperty().bind(tableView.widthProperty().multiply(0.2));

        TableColumn<Route, Integer> distance = new TableColumn<>("Distance (km)");
        distance.setCellValueFactory(new PropertyValueFactory<>("distance"));
        distance.prefWidthProperty().bind(tableView.widthProperty().multiply(0.1));

        TableColumn<Route, Integer> price = new TableColumn<>("Price");
        price.setCellValueFactory(new PropertyValueFactory<>("price"));
        price.prefWidthProperty().bind(tableView.widthProperty().multiply(0.1));


        tableView.getColumns().addAll(idColumn,
                nameColumn,
                countryFrom,
                countryTo,
                typeOfCargo,
                cargoWeight,
                distance,
                price);
        dataMenu.setDisable(false);


    }


    private void clearTableView() {
        TableColumn<Route, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        idColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.03));

        TableColumn<Route, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.1));

        TableColumn<Route, String> countryFrom = new TableColumn<>("Countries from");
        countryFrom.setCellValueFactory(new PropertyValueFactory<>("countryFrom"));
        countryFrom.prefWidthProperty().bind(tableView.widthProperty().multiply(0.1));

        TableColumn<Route, String> countryTo = new TableColumn<>("Countries to");
        countryTo.setCellValueFactory(new PropertyValueFactory<>("countryTo"));
        countryTo.prefWidthProperty().bind(tableView.widthProperty().multiply(0.1));

        TableColumn<Route, String> typeOfCargo = new TableColumn<>("Type of cargo");
        typeOfCargo.setCellValueFactory(new PropertyValueFactory<>("typeOfCargo"));
        typeOfCargo.prefWidthProperty().bind(tableView.widthProperty().multiply(0.1));

        TableColumn<Route, Integer> cargoWeight = new TableColumn<>("Weight of cargos (tons)");
        cargoWeight.setCellValueFactory(new PropertyValueFactory<>("cargoWeight"));
        cargoWeight.prefWidthProperty().bind(tableView.widthProperty().multiply(0.13));

        TableColumn<Route, Integer> distance = new TableColumn<>("Distance (km)");
        distance.setCellValueFactory(new PropertyValueFactory<>("distance"));
        distance.prefWidthProperty().bind(tableView.widthProperty().multiply(0.1));

        TableColumn<Route, Integer> price = new TableColumn<>("Price");
        price.setCellValueFactory(new PropertyValueFactory<>("price"));
        price.prefWidthProperty().bind(tableView.widthProperty().multiply(0.1));


        tableView.getColumns().addAll(idColumn,
                nameColumn,
                countryFrom,
                countryTo,
                typeOfCargo,
                cargoWeight,
                distance,
                price);
        dataMenu.setDisable(false);


    }


    private void closeApplication() {
        Platform.exit();
        System.exit(0);
    }

    private void initComponentsRefs() {
        this.menuBar = routeView.getMenuBar();
        this.tableView = routeView.getTableView();
        this.newItem = routeView.getNewItem();
        this.openItem = routeView.getOpenItem();
        this.saveItem = routeView.getSaveItem();
        this.exitItem = routeView.getExitItem();
        this.addItem = routeView.getAddItem();
        this.editItem = routeView.getEditItem();
        this.deleteItem = routeView.getDeleteItem();
        this.dataMenu = routeView.getDataMenu();
    }

    private void refreshTableView() {
        ObservableList<Route> route = FXCollections.observableArrayList(routeService.getRoutes());
        tableView.setItems(route);
        tableView.refresh();
    }

    private void showErrorDialog(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }


}
