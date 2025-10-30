package org.example.transporting2.views;

import javafx.collections.FXCollections;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.example.transporting2.controllers.RouteController;
import org.example.transporting2.models.Route;

public class RouteView extends AnchorPane {
    public TableView<Route> tableView;
    private VBox vb;
    private MenuBar menuBar;
    private Menu fileMenu;
    private MenuItem newItem;
    private MenuItem openItem;
    private MenuItem saveItem;
    private MenuItem exitItem;
    private Menu dataMenu;
    private MenuItem addItem;
    private MenuItem editItem;
    private MenuItem deleteItem;
    private ComboBox<String> cargoTypeComboBox; // Добавляем выпадающий список для фильтрации
    private RouteController routeController;

    public RouteView() {
        createUI();
        routeController = new RouteController(this);
        routeController.setCargoTypeComboBox(cargoTypeComboBox);
        styleMenuBar();
        styleMenu(); // Добавляем стили для меню и его элементов
    }

    private void styleMenuBar() {
        // Применяем CSS стили к меню бару
        menuBar.getStyleClass().add("menu-bar");
    }

    private void styleMenu() {
        // Применяем CSS стили к меню
        fileMenu.getStyleClass().add("menu");
        dataMenu.getStyleClass().add("menu");

        // Применяем CSS стили к пунктам меню
        newItem.getStyleClass().add("menu-item");
        openItem.getStyleClass().add("menu-item");
        saveItem.getStyleClass().add("menu-item");
        exitItem.getStyleClass().add("menu-item");

        addItem.getStyleClass().add("menu-item");
        editItem.getStyleClass().add("menu-item");
        deleteItem.getStyleClass().add("menu-item");
    }

    public void createUI() {
        vb = new VBox();
        vb.autosize();

        // Создаем верхнюю панель
        HBox topPanel = new HBox();

        // Создаем ComboBox для типа груза
        cargoTypeComboBox = new ComboBox<>();
        cargoTypeComboBox.setPromptText("Select Cargo Type");

        // Создаем меню
        menuBar = new MenuBar();

        // Создаем пункты меню для File
        fileMenu = new Menu("File");
        newItem = new MenuItem("New");
        openItem = new MenuItem("Open file routes");
        saveItem = new MenuItem("Save");
        exitItem = new MenuItem("Exit");

        // Добавляем пункты в File
        fileMenu.getItems().addAll(newItem, openItem, saveItem, new SeparatorMenuItem(), exitItem);

        // Создаем пункты меню для Data
        dataMenu = new Menu("Data");
        dataMenu.setDisable(true);
        addItem = new MenuItem("Add");
        editItem = new MenuItem("Edit");
        deleteItem = new MenuItem("Delete");

        // Добавляем пункты в Data
        dataMenu.getItems().addAll(addItem, editItem, deleteItem);

        // Добавляем ComboBox в верхнюю панель
        topPanel.getChildren().addAll(menuBar, cargoTypeComboBox);

        // Добавляем меню в меню бар
        menuBar.getMenus().addAll(fileMenu, dataMenu);

        // Создаем TableView
        tableView = new TableView<>();
        tableView.setMinWidth(1000);
        tableView.setMinHeight(600);

        // Добавляем все элементы в основную панель
        vb.getChildren().addAll(topPanel, tableView);
        this.getChildren().add(vb);
    }

    public TableView<Route> getTableView() {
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

    public ComboBox<String> getCargoTypeComboBox() {
        return cargoTypeComboBox;
    }
}
