package org.example.transporting2.models;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.value.ObservableValue;

public class Route {
    private int id;
    private String name;
    private String countryFrom;
    private String countryTo;
    private String typeOfCargo;
    private int cargoWeight;
    private int distance;
    private int price;

    public Route() {
    }


    public Route(int id, String name, String countryFrom, String countryTo, String typeOfCargo, int cargoWeight, int distance, int price) {
        this.id = id;
        this.name = name;
        this.countryFrom = countryFrom;
        this.countryTo = countryTo;
        this.typeOfCargo = typeOfCargo;
        this.cargoWeight = cargoWeight;
        this.distance = distance;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCountryFrom() {
        return countryFrom;
    }

    public void setCountryFrom(String countryFrom) {
        this.countryFrom = countryFrom;
    }

    public String getCountryTo() {
        return countryTo;
    }

    public void setCountryTo(String countryTo) {
        this.countryTo = countryTo;
    }

    public String getTypeOfCargo() {
        return typeOfCargo;
    }

    public void setTypeOfCargo(String typeOfCargo) {
        this.typeOfCargo = typeOfCargo;
    }

    public int getCargoWeight() {
        return cargoWeight;
    }

    public void setCargoWeight(int cargoWeight) {
        this.cargoWeight = cargoWeight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Route{" +
                "name='" + name + '\'' +
                ", countryFrom='" + countryFrom + '\'' +
                ", countryTo='" + countryTo + '\'' +
                ", typeOfCargo='" + typeOfCargo + '\'' +
                ", cargoWeight=" + cargoWeight +
                ", distance=" + distance +
                ", price=" + price +
                '}';
    }

    public StringProperty countryFromProperty() {
        return new SimpleStringProperty(countryFrom);
    }

    public ObservableValue<String> countryToProperty() {
        return new SimpleStringProperty(countryTo);
    }

    public ObservableValue<String> nameProperty() {
        return new SimpleStringProperty(name);
    }

    public ObservableValue<String> typeOfCargoProperty() {
        return new SimpleStringProperty(typeOfCargo);
    }
}
