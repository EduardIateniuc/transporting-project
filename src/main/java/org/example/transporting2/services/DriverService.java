package org.example.transporting2.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import org.example.transporting2.models.Driver;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DriverService implements ICompanyElement<Driver>, Serializable {
    private static final long serialVersionUID = 1L;
    private ArrayList<Driver> drivers;
    static final ObjectMapper objectMapper = new ObjectMapper();

    public DriverService() {
        drivers = new ArrayList<>();
    }

    public DriverService(ArrayList<Driver> drivers) {
        this.drivers = drivers;
    }

    @Override
    public List<Driver> readInfo(String fileName) {
        try {
            drivers = objectMapper.readValue(new File(fileName),
                    TypeFactory.defaultInstance().constructCollectionType(ArrayList.class, Driver.class));
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        }
        return drivers; // Return the read drivers list
    }

    @Override
    public void showInfo() {
        System.out.println("Drivers");
        for (Driver driver : drivers) {
            System.out.println(driver);
        }
    }

    @Override
    public void addInfo(Driver driver) {
        drivers.add(driver);
        System.out.println("Driver added: " + drivers.size());
    }

    @Override
    public void editInfo(Driver driver) {
        for (Driver d : drivers) {
            if (d.getId() == driver.getId()) {
                d.setName(driver.getName());
                d.setAddress(driver.getAddress());
                d.setPhoneNumber(driver.getPhoneNumber());
                d.setIdnp(driver.getIdnp());
                d.setStage(driver.getStage());
                d.setCategory(driver.getCategory());
                d.setSalary(driver.getSalary());
                System.out.println("Driver edited: " + d.getId());
            }
        }
    }

    @Override
    public void deleteInfo(Driver driver) {
        drivers.remove(driver);
    }

    @Override
    public void saveInfo(String fileName) {
        try {
            objectMapper.writeValue(new File(fileName), drivers);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void updateDriverInfo(Driver updatedDriver) {
        for (int i = 0; i < drivers.size(); i++) {
            if (drivers.get(i).getId() == updatedDriver.getId()) {
                drivers.set(i, updatedDriver); // Replace the old driver with updatedDriver
                System.out.println("Driver updated: " + updatedDriver.getId());
                return;
            }
        }
        System.out.println("Driver not found with ID: " + updatedDriver.getId());
    }

    public static Driver findDriverById(Integer id, ArrayList<Driver> drivers) {
        for (Driver driver : drivers) {
            if (driver.getId() == id) {
                return driver;
            }
        }
        return null;
    }

    public ArrayList<Driver> getDrivers() {
        return drivers;
    }

    public void setDrivers(ArrayList<Driver> drivers) {
        this.drivers = drivers;
    }
}
