package org.example.transporting2.views;

import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import org.example.transporting2.controllers.ContractController;

import java.io.IOException;

public class ContractView extends AnchorPane {
    private GridPane contractGrid;
    private VBox vb;
    private Button createContract;
    private Button saveContract;
    private Button readContract;
    private Button deleteContract;
    private Button editContract;
    private ComboBox<Integer> contractIdComboBox;
    private VBox contractDetailsVBox;



    private ContractController controller;

    public ContractView() throws IOException {
        createUI();
        controller = new ContractController(this);
    }

    public void createUI(){
        vb = new VBox();
        vb.autosize();

        // Применяем стили к кнопкам


        createContract = new Button("CREATE");
        saveContract = new Button("SAVE");
        readContract = new Button("IMPORT");
        deleteContract = new Button("DELETE");
        editContract = new Button("EDIT");

        contractIdComboBox = new ComboBox<>();
        contractDetailsVBox = new VBox();

        contractGrid = new GridPane();
        Image image = new Image("https://i.imgur.com/Rcd7vnz.png");
        BackgroundImage bImg = new BackgroundImage(image, BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT, BackgroundPosition.DEFAULT, BackgroundSize.DEFAULT);
        Background bGround = new Background(bImg);
        contractGrid.setBackground(bGround);
        contractGrid.setPadding(new Insets(10));
        contractGrid.setHgap(10);
        contractGrid.setVgap(10);



        contractGrid.add(createContract, 0, 0);
        contractGrid.add(saveContract, 1, 0);
        contractGrid.add(readContract, 2, 0);
        contractGrid.add(deleteContract, 3, 0);
        contractGrid.add(editContract, 4, 0);

        contractGrid.add(contractIdComboBox, 6, 0);

        vb.getChildren().addAll(contractGrid, contractDetailsVBox);

        this.getChildren().add(vb);

        AnchorPane.setTopAnchor(vb, 10.0);
        AnchorPane.setLeftAnchor(vb, 10.0);
        AnchorPane.setRightAnchor(vb, 10.0);
        AnchorPane.setBottomAnchor(vb, 10.0);
    }

    public GridPane getContractGrid() {
        return contractGrid;
    }

    public void setContractGrid(GridPane contractGrid) {
        this.contractGrid = contractGrid;
    }

    public VBox getVb() {
        return vb;
    }

    public void setVb(VBox vb) {
        this.vb = vb;
    }

    public Button getCreateContract() {
        return createContract;
    }

    public void setCreateContract(Button createContract) {
        this.createContract = createContract;
    }

    public Button getSaveContract() {
        return saveContract;
    }

    public void setSaveContract(Button saveContract) {
        this.saveContract = saveContract;
    }

    public Button getReadContract() {
        return readContract;
    }

    public ComboBox<Integer> getContractIdComboBox() {
        return contractIdComboBox;
    }

    public VBox getContractDetailsVBox() {
        return contractDetailsVBox;
    }

    public Button getDeleteContract() {
        return deleteContract;
    }

    public Button getEditContract() {
        return editContract;
    }


}
