package org.example.transporting2.views;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import org.example.transporting2.controllers.RouteEditController;
import org.example.transporting2.models.Route;

public class RouteEditView extends Parent {
    private TextField idField;
    private TextField routeNameField;
    private TextField countryFromField;
    private TextField countryToField;
    private TextField typeOfCargoField;
    private TextField cargoWeightField;
    private TextField distanceField;
    private TextField priceField;
    private Button addButton;

    RouteEditController routeEditController;

    public TextField getIdField() {
        return idField;
    }

    public TextField getRouteNameField() {
        return routeNameField;
    }

    public TextField getCountryFromField() {
        return countryFromField;
    }

    public TextField getCountryToField() {
        return countryToField;
    }

    public TextField getTypeOfCargoField() {
        return typeOfCargoField;
    }

    public TextField getCargoWeightField() {
        return cargoWeightField;
    }

    public TextField getDistanceField() {
        return distanceField;
    }

    public TextField getPriceField() {
        return priceField;
    }

    public Button getAddButton() {
        return addButton;
    }

    public RouteEditController getRouteEditController() {
        return routeEditController;
    }

    public RouteEditView() {
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
        gridPane.setVgap(8);

        idField = new TextField();

        Label routeNameLabel = new Label("Route Name:");
        routeNameField = new TextField();

        Label countryFromLabel = new Label("Country from:");
        countryFromField = new TextField();

        Label countryToLabel = new Label("Country to:");
        countryToField = new TextField();

        Label typeOfCargoLabel = new Label("Type of cargo:");
        typeOfCargoField = new TextField();

        Label cargoWeightLabel = new Label("Cargo weight:");
        cargoWeightField = new TextField();

        Label distanceLabel = new Label("Distance:");
        distanceField = new TextField();

        Label priceLabel = new Label("Price:");
        priceField = new TextField();

        addButton = new Button("Save");

        gridPane.add(routeNameLabel, 0, 0);
        gridPane.add(routeNameField, 1, 0);

        gridPane.add(countryFromLabel, 0, 1);
        gridPane.add(countryFromField, 1, 1);

        gridPane.add(countryToLabel, 0, 2);
        gridPane.add(countryToField, 1, 2);

        gridPane.add(typeOfCargoLabel, 0, 3);
        gridPane.add(typeOfCargoField, 1, 3);

        gridPane.add(cargoWeightLabel, 0, 4);
        gridPane.add(cargoWeightField, 1, 4);

        gridPane.add(distanceLabel, 0, 5);
        gridPane.add(distanceField, 1, 5);

        gridPane.add(priceLabel, 0, 6);
        gridPane.add(priceField, 1, 6);

        gridPane.add(addButton, 1, 7);

        this.getChildren().add(gridPane);
        routeEditController = new RouteEditController(this);
    }

    public void setRoute(Route route) {
        idField.setText(String.valueOf(route.getId()));
        routeNameField.setText(route.getName());
        countryFromField.setText(route.getCountryFrom());
        countryToField.setText(route.getCountryTo());
        typeOfCargoField.setText(route.getTypeOfCargo());
        cargoWeightField.setText(String.valueOf(route.getCargoWeight()));
        distanceField.setText(String.valueOf(route.getDistance()));
        priceField.setText(String.valueOf(route.getPrice()));
    }
}
