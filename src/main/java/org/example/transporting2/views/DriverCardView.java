package org.example.transporting2.views;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import org.example.transporting2.models.Driver;

import java.nio.file.Paths;

public class DriverCardView extends VBox{

        public DriverCardView(Driver driver) {
            setPadding(new Insets(20 , 0, 0, 75));
            setSpacing(10);
            // Display Driver's photo
            ImageView imageView = new ImageView();
            imageView.setFitWidth(150);
            imageView.setFitHeight(150);
            // Assuming driver has a method getPhotoPath() that returns the path to the photo
            String photoPath = "https://cdn-icons-png.flaticon.com/512/1535/1535791.png"; // Adjust this line if the method name is different
            if (photoPath != null && !photoPath.isEmpty()) {
                Image image = new Image(photoPath);
                imageView.setImage(image);
            } else {
                // Placeholder image if no photo is available
                Image placeholder = new Image("https://cdn-icons-png.flaticon.com/512/1535/1535791.png");
                imageView.setImage(placeholder);
            }

            // Display Driver's details
            Label nameLabel = new Label("Name: " + driver.getName());
            Label addressLabel = new Label("Address: " + driver.getAddress());
            Label phoneNumberLabel = new Label("Phone Number: " + driver.getPhoneNumber());
            Label idnpLabel = new Label("IDNP: " + driver.getIdnp());
            Label stageLabel = new Label("Stage: " + driver.getStage());
            Label categoryLabel = new Label("Category: " + driver.getCategory());
            Label salaryLabel = new Label("Salary: " + driver.getSalary());

            // Add all components to the VBox
            getChildren().addAll(imageView, nameLabel, addressLabel, phoneNumberLabel, idnpLabel, stageLabel, categoryLabel, salaryLabel);
        }

    public DriverCardView() {

    }
}

