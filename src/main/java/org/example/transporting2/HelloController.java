package org.example.transporting2;

import com.fasterxml.jackson.databind.ObjectMapper;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import org.example.transporting2.models.Branch;
import org.example.transporting2.models.Client;
import org.example.transporting2.models.Driver;
import org.example.transporting2.models.Route;
import org.example.transporting2.views.BranchView;
import org.example.transporting2.views.ClientView;
import org.example.transporting2.views.ContractView;
import org.example.transporting2.views.DriverView;
import org.example.transporting2.views.RouteView;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HelloController {
    private final HelloApplication application;
    Button driversButton;
    Button clientButton;
    Button routeButton;
    Button branchButton;
    Button contractButton;
    Button aboutButton;

    private static final ObjectMapper objectMapper = new ObjectMapper();

    HelloController(HelloApplication application) {
        this.application = application;
        initComponentsRefs();
        addListeners();
    }

    private void initComponentsRefs() {
        this.driversButton = application.getDriverButton();
        this.clientButton = application.getClientButton();
        this.routeButton = application.getRouteButton();
        this.branchButton = application.getBranchButton();
        this.contractButton = application.getContractButton();
        this.aboutButton = application.getAboutButton();
    }

    public void addListeners() {
        driversButton.setOnAction(e -> showWindow(new DriverView(), "Driver", 1000, 560));
        clientButton.setOnAction(e -> showWindow(new ClientView(), "Client", 1100, 560));
        routeButton.setOnAction(e -> showWindow(new RouteView(), "Route", 1000, 560));
        branchButton.setOnAction(e -> showWindow(new BranchView(), "Branch", 1000, 560));
        contractButton.setOnAction(e -> {
            try {
                showWindow(new ContractView(), "Contract", 700, 750);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        });
    }

    private void showWindow(Pane root, String title, double w, double h) {
        Stage stage = new Stage();
        stage.setTitle(title);
        Scene scene = new Scene(root, w, h);
        scene.getStylesheets().add(getClass().getResource("styles2.css").toExternalForm());
        stage.setScene(scene);
        stage.showAndWait();
    }

}
