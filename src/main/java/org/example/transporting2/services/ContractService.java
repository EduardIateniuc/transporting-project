package org.example.transporting2.services;



import com.fasterxml.jackson.databind.type.TypeFactory;
import org.example.transporting2.models.*;

import java.io.*;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import static org.example.transporting2.services.DriverService.objectMapper;

public class ContractService  implements ICompanyElement<Contract> {
    public  ArrayList<Contract> contracts;
    DriverService driverService;
    ClientService clientService;
    RouteService routeService;
    BranchService branchService;

    ArrayList<Client> clients;
    ArrayList<Route> routes;
    ArrayList<Driver> drivers;
    ArrayList<Branch> branches;



    public ContractService() throws IOException {
        contracts = new ArrayList<>();
        driverService = new DriverService();
        driverService.readInfo("drivers.json");
        drivers = driverService.getDrivers();
        routeService = new RouteService();
        routeService.readInfo("routes.json");
        routes = routeService.getRoutes();
        clientService = new ClientService();
        clientService.readInfo("clients.json");
        clients = clientService.getClients();
        branchService = new BranchService();
        branchService.readInfo("branches.json");
        branches = (ArrayList<Branch>) branchService.getBranches();
    }

    public void updateContract(Contract updatedContract) {
        Contract contract = findContractByNr(updatedContract.getNrContract(), contracts);
        if (contract != null) {
            contract.setDriver(updatedContract.getDriver());
            contract.setRoute(updatedContract.getRoute());
            contract.setDateOfDeparture(updatedContract.getDateOfDeparture());
            contract.setDateOfArrival(updatedContract.getDateOfArrival());
            contract.setPricePerKm(updatedContract.getPricePerKm());
            contract.setClient(updatedContract.getClient());
            contract.setBranch(updatedContract.getBranch());
            System.out.println("Contract updated: " + updatedContract.getNrContract());
        } else {
            System.out.println("Contract not found: " + updatedContract.getNrContract());
        }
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
        return null;
    }

    public  Contract findContractByNr( Integer id, ArrayList<Contract> contracts) {
        //  if(branches == null) readInfo(FilesSet.FBRANCH.getWorkFile());
        for (Contract contract : contracts) {
            if (contract.getNrContract() == id) {
                return contract;
            }
        }
        return null;
    }

    @Override
    public void showInfo() {
    }

    @Override
    public void addInfo(Contract ct) throws ParseException {
        contracts.add(ct);
        System.out.println("Agent added" + contracts.size());
    }

    @Override
    public void editInfo(Contract ct) throws ParseException {
        for (Contract contract : contracts) {
            if (contract.getNrContract() == ct.getNrContract()) {
                contract.setDriver(ct.getDriver());
                contract.setRoute(ct.getRoute());
                contract.setDateOfDeparture(ct.getDateOfDeparture());
                contract.setDateOfArrival(ct.getDateOfArrival());
                contract.setPricePerKm(ct.getPricePerKm());
                contract.setClient(ct.getClient());
                contract.setBranch(ct.getBranch());
                //System.out.println("Person edited" + person.id);
            }
        }

    }

    @Override
    public void deleteInfo(Contract contract) {
        contracts.remove(contract);

    }


    @Override
    public void saveInfo(String fileName) {
        try {

                objectMapper.writeValue(new File(fileName), contracts);

        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
            e.printStackTrace();
        }
    }





    public ArrayList<Contract> getContracts() {
        return contracts;
    }

    public ArrayList<Client> getClients() {
        return clients;
    }

    public ArrayList<Branch> getBranches() {
        return branches;
    }

    public ArrayList<Driver> getDrivers() {
        return drivers;
    }

    public ArrayList<Route> getRoutes() {
        return routes;
    }
}

