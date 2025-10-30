package org.example.transporting2.views;


import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import org.example.transporting2.controllers.DriverController;
import org.example.transporting2.models.Driver;

public class DriverView extends AnchorPane {
    public TableView tableView;
    private VBox vb;
    private MenuBar menuBar;
    private Menu fileMenu;
    private MenuItem newItem ;
    private MenuItem openItem ;
    private MenuItem saveItem ;
    private MenuItem exitItem ;
    private Menu dataMenu ;

    private MenuItem addItem ;
    private MenuItem editItem ;
    private MenuItem deleteItem ;

    private Menu driversCard;
    private MenuItem viewCards;

    DriverController driverController;

    public DriverView() {
        createUI();

        driverController = new DriverController(this);
    }

    public void createUI(){

        vb = new VBox();
        vb.autosize();

        // Create a menu bar
        menuBar = new MenuBar();
        Scene scene = menuBar.getScene();
        if (scene != null) {
            scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        }

        // Create menu items for File menu
        fileMenu = new Menu("File");
        newItem = new MenuItem("New");
        openItem = new MenuItem("Open file person");
        saveItem = new MenuItem("Save");
        exitItem = new MenuItem("Exit");
        // Add menu items to File menu
        fileMenu.getItems().addAll(newItem, openItem, saveItem, new SeparatorMenuItem(), exitItem);

        // Create menu items for Edit menu
        dataMenu = new Menu("Data");
        dataMenu.setDisable(true);
        addItem = new MenuItem("Add");
        editItem = new MenuItem("Edit");
        deleteItem = new MenuItem("Delete");

        // Add menu items to Edit menu
        dataMenu.getItems().addAll(addItem, editItem, deleteItem);


        // Creating drivers cards
        driversCard = new Menu("Drivers card");
        viewCards = new MenuItem("View cards");

        driversCard.getItems().add(viewCards);


        // Add menus to the menu bar
        menuBar.getMenus().addAll(fileMenu, dataMenu, driversCard);

        // Create a TableView
        tableView = new TableView<>();
        tableView.setMinWidth(1000);
        tableView.setMinHeight(600);

        vb.getChildren().addAll(menuBar,tableView);

        this.getChildren().add(vb);
    }

    public TableView<Driver> getTableView() {
        return tableView;
    }

    public MenuBar getMenuBar() {
        return menuBar;
    }

    public MenuItem getNewItem() {
        return newItem;
    }

    public MenuItem getOpenItem() {
        return openItem;
    }

    public MenuItem getSaveItem() {
        return saveItem;
    }

    public MenuItem getExitItem() {
        return exitItem;
    }


    public MenuItem getAddItem() {
        return addItem;
    }

    public MenuItem getEditItem() {
        return editItem;
    }

    public MenuItem getDeleteItem() {
        return deleteItem;
    }

    public Menu getDataMenu() {
        return dataMenu;
    }

    public Menu getDriversCard() {
        return driversCard;
    }

    public MenuItem getViewCards() {
        return viewCards;
    }
}
