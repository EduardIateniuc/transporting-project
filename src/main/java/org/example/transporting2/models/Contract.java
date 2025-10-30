package org.example.transporting2.models;

import org.example.transporting2.services.DriverService;

import java.util.Date;

public class Contract {
    private int nrContract;
    private Client client;
    private Driver driver;
    private Route route;
    private Branch branch;
    private Date dateOfDeparture;
    private Date dateOfArrival;
    private int pricePerKm;

    public Contract() {
    }

    public Contract(int id, Client client, Driver driver, Route route, Branch branch, Date dateOfDeparture, Date dateOfArrival, int pricePerKm) {
        this.nrContract = id;
        this.client = client;
        this.driver = driver;
        this.route = route;
        this.dateOfDeparture = dateOfDeparture;
        this.dateOfArrival = dateOfArrival;
        this.branch = branch;
        this.pricePerKm = pricePerKm;
    }

    public void calculateAndSetDriverSalary() {
        int salary;

        if(driver.getStage() < 5)
            salary = (int) (this.pricePerKm * this.route.getDistance() * 0.01);
        else if(driver.getStage() < 10)
            salary = (int) (this.pricePerKm * this.route.getDistance() * 0.025);
        else salary = (int) (this.pricePerKm * this.route.getDistance() * 0.05);

        this.driver.setSalary(salary);

        // Save the updated driver information to file
        DriverService driverService = new DriverService();
        driverService.readInfo("drivers.json"); // Ensure we have the latest data
        driverService.updateDriverInfo(this.driver); // Update the driver information
        driverService.saveInfo("drivers.json"); // Save the updated list to file
    }


    public Date getDateOfDeparture() {
        return dateOfDeparture;
    }

    public void setDateOfDeparture(Date dateOfDeparture) {
        this.dateOfDeparture = dateOfDeparture;
    }

    public Date getDateOfArrival() {
        return dateOfArrival;
    }

    public void setDateOfArrival(Date dateOfArrival) {
        this.dateOfArrival = dateOfArrival;
    }

    public int getNrContract() {
        return nrContract;
    }

    public void setNrContract(int nrContract) {
        this.nrContract = nrContract;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    public Route getRoute() {
        return route;
    }

    public void setRoute(Route route) {
        this.route = route;
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }

    public int getPricePerKm() {
        return pricePerKm;
    }

    public void setPricePerKm(int pricePerKm) {
        this.pricePerKm = pricePerKm;
    }

    public double calculateTotalPrice() {
        return route.getDistance() * pricePerKm;
    }

    @Override
    public String toString() {
        return "Contract{" +
                "id=" + nrContract +
                "client=" + client +
                ", driver=" + driver +
                ", route=" + route +
                ", branch=" + branch +
                ", dateOfDeparture=" + dateOfDeparture +
                ", dateOfArrival=" + dateOfArrival +
                ", pricePerKM=" + pricePerKm +
                '}';
    }
}




