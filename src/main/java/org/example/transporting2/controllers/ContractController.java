package org.example.transporting2.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import org.example.transporting2.models.Contract;
import org.example.transporting2.services.ContractService;
import org.example.transporting2.views.ContractEditView;
import org.example.transporting2.views.ContractView;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ContractController {
    @FXML
    GridPane contractGrid;
    @FXML
    private Button createContract;
    @FXML
    private Button saveContract;
    @FXML
    private Button readContract;
    @FXML
    private Button deleteContract;
    @FXML
    private Button editContract;
    @FXML
    private ComboBox<Integer> contractIdComboBox;
    @FXML
    private VBox contractDetailsVBox;






    // Другие существующие поля и методы





    private ContractView contractView;
    private ContractService contractService;
    private static ObjectMapper objectMapper = new ObjectMapper();

    public ContractController(ContractView contractView) throws IOException {
        this.contractView = contractView;
        initComponentsRefs();
        addListeners();
        contractService = new ContractService();

    }

    private void deleteContract() {
        Integer selectedId = contractIdComboBox.getValue();
        if (selectedId != null) {
            Contract contractToDelete = contractService.getContracts().stream()
                    .filter(contract -> contract.getNrContract() == selectedId)
                    .findFirst().orElse(null);

            if (contractToDelete != null) {
                contractService.getContracts().remove(contractToDelete);
                updateContractIdComboBox();
                contractDetailsVBox.getChildren().clear();
            }
        }
    }

    private void addListeners() {
        createContract.setOnAction(event -> addInfo());
        saveContract.setOnAction(event -> saveToFile());
        readContract.setOnAction(event -> readFromFile());
        contractIdComboBox.setOnAction(event -> displayContractDetails());
        deleteContract.setOnAction(event -> deleteContract());
        editContract.setOnAction(event -> editContract());


    }



    private void saveToFile() {
        contractService.saveInfo("contracts.json");
    }

    private void addInfo() {
        Stage stage = new Stage();
        stage.setTitle("Add new contract");
        ContractEditView contractEditView = new ContractEditView();
        contractEditView.getContractEditController().setContractService(contractService);
        contractEditView.getContractEditController().fillComboBox();
        contractEditView.getContractEditController().setMode("add");
        stage.setScene(new Scene(contractEditView, 340, 300));
        stage.showAndWait();
    }

    public List<Contract> readFromFile(String fileName) throws IOException {
        File file = new File(fileName);
        if (!file.exists() || file.length() == 0) {
            throw new IOException("File is empty or does not exist");
        }
        return objectMapper.readValue(file,
                objectMapper.getTypeFactory().constructCollectionType(List.class, Contract.class));
    }

    private void showErrorDialog(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void readFromFile() {
        try {
            List<Contract> contracts = readFromFile("contracts.json");
            contractService.getContracts().clear();
            contracts.forEach(contract -> contract.calculateAndSetDriverSalary()); // Calculate and set the salary for each contract
            contractService.getContracts().addAll(contracts);
            updateContractIdComboBox();
        } catch (IOException e) {
            showErrorDialog("Error reading file", "Unable to read from file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void updateContractIdComboBox() {
        contractIdComboBox.getItems().clear();
        for (Contract contract : contractService.getContracts()) {
            contractIdComboBox.getItems().add(contract.getNrContract());
        }
    }

    private void editContract() {
        Integer selectedId = contractIdComboBox.getValue();
        if (selectedId != null) {
            Contract contractToEdit = contractService.getContracts().stream()
                    .filter(contract -> contract.getNrContract() == selectedId)
                    .findFirst().orElse(null);

            if (contractToEdit != null) {
                Stage stage = new Stage();
                stage.setTitle("Edit contract");
                ContractEditView contractEditView = new ContractEditView();
                contractEditView.getContractEditController().setContractService(contractService);
                contractEditView.getContractEditController().fillComboBox();
                contractEditView.getContractEditController().setMode("edit");
                contractEditView.getContractEditController().setEditedNr(contractToEdit.getNrContract());
                contractEditView.getContractEditController().setContractToEdit(contractToEdit); // Новая строка
                stage.setScene(new Scene(contractEditView, 340, 300));
                stage.showAndWait();
            }
        }
        displayContractDetails();
    }

    private void displayContractDetails() {
        Integer selectedId = contractIdComboBox.getValue();
        if (selectedId != null) {
            Contract selectedContract = contractService.getContracts().stream()
                    .filter(contract -> contract.getNrContract() == selectedId)
                    .findFirst().orElse(null);

            if (selectedContract != null) {
                selectedContract.calculateAndSetDriverSalary(); // Calculate and set the driver's salary

                contractDetailsVBox.getChildren().clear();

                GridPane contractGrid = new GridPane();
                String imageUrl = "https://i.pinimg.com/736x/c0/06/85/c0068535f4ac68f7153829949b208808.jpg";
                Image image = new Image(imageUrl);

                if (image.isError()) {
                    System.out.println("Error loading image: " + image.getException().getMessage());
                } else {
                    System.out.println("Image loaded successfully from URL: " + imageUrl);
                }

                BackgroundSize backgroundSize = new BackgroundSize(1200, 800, false, false, true, false);
                BackgroundImage bImg = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT,
                        BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, backgroundSize);
                Background bGround = new Background(bImg);
                contractGrid.setBackground(bGround);
                contractGrid.setPadding(new Insets(15));
                contractGrid.setHgap(41.5);
                contractGrid.setVgap(41.5);

                Label nrContract = new Label("ID: " + selectedContract.getNrContract());
                Label nameOfClient = new Label("Договор заключен между клиентом - " + selectedContract.getClient().getName() +
                        " и водителем \n" + selectedContract.getDriver().getName() + " - представитель компании " +
                        selectedContract.getClient().getCompanyName() + ". \n Отделение " + selectedContract.getBranch().getBranchName() +
                        " по адрессу " + selectedContract.getBranch().getAddress() + "\n");
                Label clientPhone = new Label("Номера для связи: \nКлиент        -       " + selectedContract.getClient().getPhoneNumber() + "\n" +
                        "Водитель       -      " + selectedContract.getDriver().getPhoneNumber() + "\n" +
                        "Отделение     -      " + selectedContract.getBranch().getPhoneNumber() + "\n");
                Label clientCompanyName = new Label(selectedContract.getRoute().getCountryFrom() + "   -   " +
                        selectedContract.getRoute().getCountryTo() + " (" + selectedContract.getRoute().getDistance() + "km)" + "\n" +
                        "Тип груза " + selectedContract.getRoute().getTypeOfCargo() + " на вес - " +
                        selectedContract.getRoute().getCargoWeight());
                Label contractPrice = new Label("Contract Price: " + selectedContract.getPricePerKm() * selectedContract.getRoute().getDistance() + "(RUB)" +
                        "\n" + "In EU: " + (selectedContract.getPricePerKm() * selectedContract.getRoute().getDistance()) / 100 + "\n" +
                        "In MDL: " + (selectedContract.getPricePerKm() * selectedContract.getRoute().getDistance()) / 5.2);

                Label driverSalary = new Label("Driver's Salary: " + selectedContract.getDriver().getSalary() + "(RUB)");

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

                LocalDate departureDate = selectedContract.getDateOfDeparture().toInstant()
                        .atZone(ZoneId.systemDefault()).toLocalDate();
                LocalDate arrivalDate = selectedContract.getDateOfArrival().toInstant()
                        .atZone(ZoneId.systemDefault()).toLocalDate();

                Label date = new Label("\n                                " + departureDate.format(formatter) + "                                                       " + arrivalDate.format(formatter) + "\n");

                Label driverPhone = new Label("                                           ");

                contractGrid.add(nrContract, 0, 0);
                contractGrid.add(nameOfClient, 1, 3);
                contractGrid.add(clientPhone, 1, 4);
                contractGrid.add(clientCompanyName, 1, 5);
                contractGrid.add(contractPrice, 1, 6);
                contractGrid.add(date, 1, 7);

                contractGrid.add(driverPhone, 0, 9);

                contractDetailsVBox.getChildren().add(contractGrid);
            }
        }
    }





    private void initComponentsRefs() {
        this.createContract = contractView.getCreateContract();
        this.saveContract = contractView.getSaveContract();
        this.readContract = contractView.getReadContract();
        this.contractIdComboBox = contractView.getContractIdComboBox();
        this.contractDetailsVBox = contractView.getContractDetailsVBox();
        this.deleteContract = contractView.getDeleteContract();
        this.editContract = contractView.getEditContract();
    }
}
