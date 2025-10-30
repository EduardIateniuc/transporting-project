package org.example.transporting2.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import org.example.transporting2.models.Driver;
import org.example.transporting2.models.Route;

import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RouteService implements ICompanyElement<Route>, Serializable {
    private static final long serialVersionUID = 1L;
    private ArrayList<Route> routes;
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public RouteService() {
        routes = new ArrayList<>();
    }

    @Override
    public List<Driver> readInfo(String fileName) {
        try {
            routes = objectMapper.readValue(new File(fileName),
                    TypeFactory.defaultInstance().constructCollectionType(ArrayList.class, Route.class));
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void showInfo() {
        System.out.println("Drivers");
        for (Route route : routes) {
            System.out.println(route);
        }
    }

    @Override
    public void addInfo(Route route) {
        routes.add(route);
        System.out.println("Route added: " + routes.size());
    }

    @Override
    public void editInfo(Route route) {
        for (Route r: routes) {
            if (r.getId() == route.getId()) {
                r.setName(route.getName());
                r.setCountryFrom(route.getCountryFrom());
                r.setCountryTo(route.getCountryTo());
                r.setTypeOfCargo(route.getTypeOfCargo());
                r.setCargoWeight(route.getCargoWeight());
                r.setDistance(route.getDistance());
                r.setPrice(route.getPrice());
                System.out.println("Driver edited: " + r.getId());
            }
        }
    }

    @Override
    public void deleteInfo(Route route) {
        routes.remove(route);
    }


    public List<Route> filtered(String cargoType) {
        return routes.stream()
                .filter(route -> route.getTypeOfCargo().equalsIgnoreCase(cargoType))
                .collect(Collectors.toList());
    }

    @Override
    public void saveInfo(String fileName) {
        try {
            objectMapper.writeValue(new File(fileName), routes);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static Route findRoutesById(Integer id, ArrayList<Route> routes) {
        for (Route route : routes) {
            if (route.getId() == id) {
                return route;
            }
        }
        return null;
    }

    public ArrayList<Route> getRoutes() {
        return routes;
    }

    public void setRoutes(ArrayList<Route> routes) {
        this.routes = routes;
    }
}
