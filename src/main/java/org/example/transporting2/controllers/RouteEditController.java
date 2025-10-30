package org.example.transporting2.controllers;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.TextField;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import org.example.transporting2.models.Route;
import org.example.transporting2.services.RouteService;
import org.example.transporting2.views.RouteEditView;
import java.text.ParseException;

public class RouteEditController extends Parent {
    private TextField routeNameField;
    private TextField countryFromField;
    private TextField countryToField;
    private TextField typeOfCargoField;
    private TextField cargoWeightField;
    private TextField distanceField;
    private TextField priceField;
    private Button addButton;

    private RouteEditView routeEditView;
    private RouteService routeService;

    private String mode;
    private Integer editedId = null;

    public RouteEditController() {
    }

    public RouteEditController(RouteEditView routeEditView) {
        this.routeEditView = routeEditView;
        initComponentsRefs();
        addListeners();
    }

    private void addListeners() {
        addButton.setOnAction(e -> {
            try {
                clearErrorLabels();
                if (this.mode.equals("edit")) {
                    editRoute();
                } else {
                    addRoute();
                }
                ((Stage)((Node)e.getSource()).getScene().getWindow()).close();
            } catch (Exception ex) {
                showAlert("Validation Error", ex.getMessage());
            }
        });
    }

    private void editRoute() throws Exception {
        if (editedId == null) return;
        Route route = routeService.findRoutesById(editedId, routeService.getRoutes());

        String name = validateName(routeNameField.getText());
        String from = validateAddress(countryFromField.getText());
        String to = validateAddress(countryToField.getText());
        String typeOfCargo = validateTypeOfCargo(typeOfCargoField.getText());
        int weight = validateWeight(cargoWeightField.getText());
        int distance = validateDistance(distanceField.getText());
        int price = validatePrice(priceField.getText());

        route.setName(name);
        route.setCountryFrom(from);
        route.setCountryTo(to);
        route.setTypeOfCargo(typeOfCargo);
        route.setCargoWeight(weight);
        route.setDistance(distance);
        route.setPrice(price);

        routeService.editInfo(route);
    }

    private void addRoute() throws Exception {
        String name = validateName(routeNameField.getText());
        String from = validateAddress(countryFromField.getText());
        String to = validateAddress(countryToField.getText());
        String typeOfCargo = validateTypeOfCargo(typeOfCargoField.getText());
        int weight = validateWeight(cargoWeightField.getText());
        int distance = validateDistance(distanceField.getText());
        int price = validatePrice(priceField.getText());

        int id = routeService.getRoutes().isEmpty() ? 1 : routeService.getRoutes().get(routeService.getRoutes().size() - 1).getId() + 1;
        Route route = new Route(id, name, from, to, typeOfCargo, weight, distance, price);

        routeService.addInfo(route);
    }

    private String validateName(String name) throws Exception {
        if (name == null || name.trim().isEmpty()) {
            throw new Exception("Route Name cannot be empty");
        }
        return name;
    }

    private String validateAddress(String address) throws Exception {
        if (address == null || address.trim().isEmpty()) {
            throw new Exception("Country name cannot be empty");
        }
        return address;
    }

    private String validateTypeOfCargo(String typeOfCargo) throws Exception {
        if (typeOfCargo == null || typeOfCargo.trim().isEmpty()) {
            throw new Exception("Type of Cargo cannot be empty");
        }
        return typeOfCargo;
    }

    private int validateWeight(String weight) throws Exception {
        try {
            int value = Integer.parseInt(weight);
            if (value < 0) {
                throw new Exception("Weight must be a positive number");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new Exception("Weight must be a valid number");
        }
    }

    private int validateDistance(String distance) throws Exception {
        try {
            int value = Integer.parseInt(distance);
            if (value < 0) {
                throw new Exception("Distance must be a positive number");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new Exception("Distance must be a valid number");
        }
    }

    private int validatePrice(String price) throws Exception {
        try {
            int value = Integer.parseInt(price);
            if (value < 0) {
                throw new Exception("Price must be a positive number");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new Exception("Price must be a valid number");
        }
    }

    private void clearErrorLabels() {
        // Clear error labels if any
    }

    private void initComponentsRefs() {
        this.routeNameField = routeEditView.getRouteNameField();
        this.countryFromField = routeEditView.getCountryFromField();
        this.countryToField = routeEditView.getCountryToField();
        this.typeOfCargoField = routeEditView.getTypeOfCargoField();
        this.cargoWeightField = routeEditView.getCargoWeightField();
        this.distanceField = routeEditView.getDistanceField();
        this.priceField = routeEditView.getPriceField();
        this.addButton = routeEditView.getAddButton();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public void setEditedId(Integer editedId) {
        this.editedId = editedId;
    }

    public void setRouteService(RouteService routeService) {
        this.routeService = routeService;
    }

    public void setEtitedId(int etitedId) {
        this.editedId = etitedId;
    }
}
