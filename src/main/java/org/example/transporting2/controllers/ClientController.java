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
import org.example.transporting2.models.Client;
import org.example.transporting2.services.ClientService;
import org.example.transporting2.views.ClientEditView;
import org.example.transporting2.views.DriverEditView;
import org.example.transporting2.views.ClientView;
import org.json.simple.parser.ParseException;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class ClientController implements Initializable {
    private MenuBar menuBar;
    @FXML
    private TableView<Client> tableView;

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

    private ClientView clientView;
    private ClientService clientService;
    private static ObjectMapper objectMapper = new ObjectMapper();

    public ClientController(ClientView clientView) {
        this.clientView = clientView;
        initComponentsRefs();
        addListeners();
        clientService = new ClientService();
    }

    public ClientController() {
        clientService = new ClientService();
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
            clientService.saveInfo("clients.json");
        } catch (Exception e) {
            showErrorDialog("Error saving file", "Unable to save to file: " + e.getMessage());
        }
    }

    private void deleteInfo() {
        Client client = tableView.getSelectionModel().getSelectedItem();
        if (client != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation");
            alert.setHeaderText(String.format("Are you sure to delete %s?", client.getName()));

            Optional<ButtonType> option = alert.showAndWait();
            if (option.isPresent() && option.get() == ButtonType.OK) {
                clientService.deleteInfo(client);
                refreshTableView();
                saveToFile();
            }
        }
    }


    private void editInfo() {
        Client client = tableView.getSelectionModel().getSelectedItem();
        if (client != null) {
            Stage stage = new Stage();
            stage.setTitle("Edit Client");
            ClientEditView clientEditView = new ClientEditView();
            clientEditView.getClientEditController().setClientService(clientService);
            clientEditView.getClientEditController().setMode("edit");
            clientEditView.getClientEditController().setEtitedId(client.getId());
            clientEditView.setClient(client);

            Scene scene = new Scene(clientEditView, 340, 300);
            stage.setScene(scene);
            stage.showAndWait();

            refreshTableView();
            saveToFile();
        }
    }


    private void addInfo() {
        Stage stage = new Stage();
        stage.setTitle("Add New Client");
        ClientEditView clientEditView = new ClientEditView();
        clientEditView.getClientEditController().setClientService(clientService);
        clientEditView.getClientEditController().setMode("add");

        Scene scene = new Scene(clientEditView, 340, 300);
        stage.setScene(scene);
        stage.showAndWait();

        refreshTableView();
        saveToFile();
    }




    public List<Client> readFromFile(String fileName) throws IOException {
        File file = new File(fileName);
        if (!file.exists() || file.length() == 0) {
            throw new IOException("File is empty or does not exist");
        }
        return objectMapper.readValue(file,
                objectMapper.getTypeFactory().constructCollectionType(List.class, Client.class));
    }

    private void readFromFile() throws IOException, ParseException {
        try {
            List<Client> clientsList = readFromFile("clients.json");
            clientService.getClients().clear();
            clientService.getClients().addAll(clientsList);
            refreshTableView();
            for(Client client : clientService.getClients()) {
                System.out.println(client.toString());
            }
        } catch (IOException e) {
            showErrorDialog("Error reading file", "Unable to read from file: " + e.getMessage());
            e.printStackTrace();
        }

        ObservableList<Client> clients = FXCollections.observableArrayList(clientService.getClients() );
        tableView.setItems(clients);

        TableColumn<Client, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        idColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.02));

        TableColumn<Client, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.1));

        TableColumn<Client, String> addressColumn = new TableColumn<>("Address");
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        addressColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.253));

        TableColumn<Client, String> phoneNumberColumn = new TableColumn<>("PhoneNumber");
        phoneNumberColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        phoneNumberColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.11));

        TableColumn<Client, Integer> idnpColumn = new TableColumn<>("Idnp");
        idnpColumn.setCellValueFactory(new PropertyValueFactory<>("idnp"));
        idnpColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.11));

        TableColumn<Client, String> companyNameColumn = new TableColumn<>("Company Name");
        companyNameColumn.setCellValueFactory(new PropertyValueFactory<>("companyName"));
        companyNameColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Client, String> emailColumn = new TableColumn<>("Email");
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        emailColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.2));


        tableView.getColumns().addAll(idColumn, nameColumn, addressColumn, phoneNumberColumn, idnpColumn, companyNameColumn, emailColumn);
        dataMenu.setDisable(false);
    }


    private void clearTableView() {
        TableColumn<Client, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        idColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.03));

        TableColumn<Client, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nameColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Client, String> addressColumn = new TableColumn<>("Address");
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        addressColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Client, String> phoneNumberColumn = new TableColumn<>("PhoneNumber");
        phoneNumberColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        phoneNumberColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Client, Integer> idnpColumn = new TableColumn<>("Idnp");
        idnpColumn.setCellValueFactory(new PropertyValueFactory<>("idnp"));
        idnpColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Client, String> companyNameColumn = new TableColumn<>("Company Name");
        companyNameColumn.setCellValueFactory(new PropertyValueFactory<>("companyName"));
        companyNameColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Client, String> emailColumn = new TableColumn<>("Email");
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        emailColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));


        tableView.getColumns().addAll(idColumn, nameColumn, addressColumn, phoneNumberColumn, idnpColumn, companyNameColumn, emailColumn);
        dataMenu.setDisable(false);
    }


    private void closeApplication() {
        Platform.exit();
        System.exit(0);
    }

    private void initComponentsRefs() {
        this.menuBar = clientView.getMenuBar();
        this.tableView = clientView.getTableView();
        this.newItem = clientView.getNewItem();
        this.openItem = clientView.getOpenItem();
        this.saveItem =clientView.getSaveItem();
        this.exitItem =clientView.getExitItem();
        this.addItem = clientView.getAddItem();
        this.editItem =clientView.getEditItem();
        this.deleteItem = clientView.getDeleteItem();
        this.dataMenu =clientView.getDataMenu();
    }

    private void refreshTableView() {
        ObservableList<Client> clients = FXCollections.observableArrayList(clientService.getClients());
        tableView.setItems(clients);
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

