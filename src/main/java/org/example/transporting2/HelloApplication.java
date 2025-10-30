package org.example.transporting2;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.VPos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    GridPane gridPane;
    private Button driverButton;
    private Button clientButton;
    private Button routeButton;
    private Button branchButton;
    private Button contractButton;
    @FXML
    private Button aboutButton;

    Stage primaryStage;
    HelloController helloController;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        createUI();
        helloController = new HelloController(this);

        Scene scene = new Scene(gridPane, 800, 600);
        scene.getStylesheets().add(getClass().getResource("styles.css").toExternalForm());

        primaryStage.setScene(scene);
        primaryStage.setTitle("Insurance Company");
        primaryStage.getIcons().add(new Image("https://images.vexels.com/media/users/3/141120/isolated/preview/a5ff757d7423e6c757795e7b60183180-rocket-round-icon.png"));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

    public void createUI() {
        AnchorPane anchorPane = new AnchorPane();
        gridPane = new GridPane();
        Image image = new Image("https://i.pinimg.com/originals/21/cc/d0/21ccd0e8897e00e9c19eeac49dc47288.gif");
        BackgroundImage bImg = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
        Background bGround = new Background(bImg);
        gridPane.setBackground(bGround);
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(15);
        gridPane.setVgap(15);

        // Create buttons
        driverButton = new Button("Drivers");
        setButtonProperties(driverButton, "https://cdn-icons-png.flaticon.com/512/2942/2942807.png");

        clientButton = new Button("Clients");
        setButtonProperties(clientButton, "https://cdn.dribbble.com/users/291221/screenshots/1425333/media/a31ffd762ce7c7c48d6484c6bdcc63a4.gif");

        routeButton = new Button("Routes");
        setButtonProperties(routeButton, "https://cdn-icons-gif.flaticon.com/11933/11933440.gif");

        branchButton = new Button("Branches");
        setButtonProperties(branchButton, "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSZ2wsSb1FRM3Op7LM2K-9r8gdJy-KeKXC2wQ&s");

        contractButton = new Button("Draw up a contract");
        setButtonProperties(contractButton, "https://cdn.dribbble.com/users/4706493/screenshots/12030660/media/28c94bdba213eece520cc42e958078f9.gif");

        aboutButton = new Button();
        setButtonProperties(aboutButton, "https://cdn0.iconfinder.com/data/icons/apple-apps/100/Apple_Settings-512.png");

        aboutButton.getStyleClass().add("about-button");

        aboutButton.setOnAction(e -> showAboutCreator());
        gridPane.add(aboutButton, 5, 0);

        // Add buttons to the GridPane
        gridPane.add(driverButton, 0, 0);
        gridPane.add(clientButton, 1, 0);
        gridPane.add(routeButton, 2, 0);
        gridPane.add(branchButton, 3, 0);
        gridPane.add(contractButton, 4, 0);
        // Ваш код для создания кнопок и других элементов


    }

    private void showAboutCreator() {
        Label creatorInfo = new Label("Application created by\n Eduard Iatseniuc\n" +
                "Contact: eduardaceman@gmail.com");

        // Create buttons to open profiles

        Hyperlink vkLink = new Hyperlink("VKontakte");
        vkLink.setOnAction(e -> openLink("https://vk.com/bricenimldv"));

        Hyperlink instagramLink = new Hyperlink("Instagram");
        instagramLink.setOnAction(e -> openLink("https://www.instagram.com/___eduard____/"));

        Hyperlink telegramLink = new Hyperlink("Telegram");
        telegramLink.setOnAction(e -> openLink("https://t.me/nenadopjpjpj"));

        // Create a VBox to hold the buttons
        VBox buttonsBox = new VBox(10);
        buttonsBox.getChildren().addAll(vkLink, instagramLink, telegramLink);
        buttonsBox.setPadding(new Insets(10));

        // Create a title label
        Text titleLabel = new Text("About Creator");
        titleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));

        // Create and show the About Creator view
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("About Creator");
        alert.setHeaderText(null);
        alert.getDialogPane().setContent(new VBox(titleLabel, creatorInfo, buttonsBox)); // Set the content to include buttons
        alert.showAndWait();
    }

    public void setButtonProperties(Button button, String imageName) {
        Image img = new Image(imageName);
        ImageView view = new ImageView(img);
        view.setFitHeight(70);
        view.setPreserveRatio(true);
        button.setPrefSize(90, 70);
        button.setGraphic(view);
        button.setContentDisplay(ContentDisplay.TOP);
        button.setStyle("-fx-font-size:16");  // Это можно удалить, так как стиль задается в CSS
    }

    private void openLink(String url) {
        try {
            java.awt.Desktop.getDesktop().browse(java.net.URI.create(url));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Button getDriverButton() {
        return driverButton;
    }

    public Button getClientButton() {
        return clientButton;
    }

    public Button getRouteButton() {
        return routeButton;
    }

    public Button getBranchButton() {
        return branchButton;
    }

    public Button getContractButton() {
        return contractButton;
    }

    public Button getAboutButton() {
        return aboutButton;
    }
}
