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
import org.example.transporting2.models.Branch;
import org.example.transporting2.services.BranchService;
import org.example.transporting2.views.BranchEditView;
import org.example.transporting2.views.BranchView;
import org.json.simple.parser.ParseException;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class BranchController implements Initializable {
    private MenuBar menuBar;
    @FXML
    private TableView<Branch> tableView;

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


    private BranchView branchView;
    private BranchService branchService;
    private static ObjectMapper objectMapper = new ObjectMapper();

    public BranchController(BranchView branchView) {
        this.branchView = branchView;
        initComponentsRefs();
        addListeners();
        branchService = new BranchService();
    }

    public BranchController() {
        branchService = new BranchService();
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
        addItem.setOnAction(e -> {
            try {
                addInfo();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        editItem.setOnAction(e -> {
            try {
                editInfo();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
        deleteItem.setOnAction(e -> {
            try {
                deleteInfo();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
    }

    private void saveToFile() {
        try {
            branchService.saveInfo("branches.json");
        } catch (Exception e) {
            showErrorDialog("Error saving file", "Unable to save to file: " + e.getMessage());
        }
    }



    private void deleteInfo() throws IOException {
        Branch branch = tableView.getSelectionModel().getSelectedItem();
        if (branch != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation");
            alert.setHeaderText(String.format("Are you sure to delete %s?", branch.getBranchName()));

            Optional<ButtonType> option = alert.showAndWait();
            if (option.isPresent() && option.get() == ButtonType.OK) {
                branchService.deleteInfo(branch);
                refreshTableView();
                saveToFile();
            }
        }
    }


    private void editInfo() throws IOException {
        Branch branch = tableView.getSelectionModel().getSelectedItem();
        if (branch != null) {
            Stage stage = new Stage();
            stage.setTitle("Edit Branch");
            BranchEditView branchEditView = new BranchEditView();
            branchEditView.getBranchEditController().setBranchService(branchService);
            branchEditView.getBranchEditController().setMode("edit");

            branchEditView.getBranchEditController().setEtitedId(branch.getId());
            branchEditView.setBranch(branch);

            Scene scene = new Scene(branchEditView, 340, 300);
            stage.setScene(scene);
            stage.showAndWait();

            refreshTableView();
            saveToFile();

            ObservableList<Branch> branchs = FXCollections.observableArrayList(branchService.getBranches() );
            tableView.setItems(branchs);
            tableView.refresh();
        }
    }


    private void addInfo() throws IOException {
        Stage stage = new Stage();
        stage.setTitle("Add New Branch");
        BranchEditView branchEditView = new BranchEditView();
        branchEditView.getBranchEditController().setBranchService(branchService);
        branchEditView.getBranchEditController().setMode("add");

        Scene scene = new Scene(branchEditView, 340, 300);
        stage.setScene(scene);
        stage.showAndWait();

        refreshTableView();
        saveToFile();
    }




    public List<Branch> readFromFile(String fileName) throws IOException {
        File file = new File(fileName);
        if (!file.exists() || file.length() == 0) {
            throw new IOException("File is empty or does not exist");
        }
        return objectMapper.readValue(file,
                objectMapper.getTypeFactory().constructCollectionType(List.class, Branch.class));
    }

    private void readFromFile() throws IOException, ParseException {
        try {
            List<Branch> branchsList = readFromFile("branches.json");
            branchService.getBranches().clear();
            branchService.getBranches().addAll(branchsList);
            refreshTableView();
            for(Branch branch : branchService.getBranches()) {
                System.out.println(branch.toString());
            }
        } catch (IOException e) {
            showErrorDialog("Error reading file", "Unable to read from file: " + e.getMessage());
            e.printStackTrace();
        }

        ObservableList<Branch> branches = FXCollections.observableArrayList(branchService.getBranches() );
        tableView.setItems(branches);

        TableColumn<Branch, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        idColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.03));

        TableColumn<Branch, String> branchName = new TableColumn<>("Name");
        branchName.setCellValueFactory(new PropertyValueFactory<>("branchName"));
        branchName.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Branch, String> cityColumn = new TableColumn<>("City");
        cityColumn.setCellValueFactory(new PropertyValueFactory<>("city"));
        cityColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Branch, String> addressColumn = new TableColumn<>("Address");
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        addressColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Branch, String> phoneNumberColumn = new TableColumn<>("Phone Number");
        phoneNumberColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        phoneNumberColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Branch, String> typeOfProduct = new TableColumn<>("Type of Product");
        typeOfProduct.setCellValueFactory(new PropertyValueFactory<>("typeOfProduct"));
        typeOfProduct.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        tableView.getColumns().addAll(idColumn, branchName, cityColumn, addressColumn, phoneNumberColumn, typeOfProduct);
        dataMenu.setDisable(false);
    }


    private void clearTableView() {
        TableColumn<Branch, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        idColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.03));

        TableColumn<Branch, String> branchName = new TableColumn<>("Name");
        branchName.setCellValueFactory(new PropertyValueFactory<>("branchName"));
        branchName.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Branch, String> cityColumn = new TableColumn<>("City");
        cityColumn.setCellValueFactory(new PropertyValueFactory<>("city"));
        cityColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Branch, String> addressColumn = new TableColumn<>("Address");
        addressColumn.setCellValueFactory(new PropertyValueFactory<>("address"));
        addressColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Branch, String> phoneNumberColumn = new TableColumn<>("Phone Number");
        phoneNumberColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        phoneNumberColumn.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        TableColumn<Branch, String> typeOfProduct = new TableColumn<>("Type of Product");
        typeOfProduct.setCellValueFactory(new PropertyValueFactory<>("typeOfProduct"));
        typeOfProduct.prefWidthProperty().bind(tableView.widthProperty().multiply(0.15));

        tableView.getColumns().addAll(idColumn, branchName, cityColumn, addressColumn, phoneNumberColumn, typeOfProduct);
        dataMenu.setDisable(false);
    }


    private void closeApplication() {
        Platform.exit();
        System.exit(0);
    }

    private void initComponentsRefs() {
        this.menuBar = branchView.getMenuBar();
        this.tableView = branchView.getTableView();
        this.newItem = branchView.getNewItem();
        this.openItem = branchView.getOpenItem();
        this.saveItem = branchView.getSaveItem();
        this.exitItem = branchView.getExitItem();
        this.addItem = branchView.getAddItem();
        this.editItem = branchView.getEditItem();
        this.deleteItem = branchView.getDeleteItem();
        this.dataMenu = branchView.getDataMenu();
    }

    private void refreshTableView() throws IOException {
        ObservableList<Branch> branches = FXCollections.observableArrayList(branchService.getBranches());
        tableView.setItems(branches);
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


