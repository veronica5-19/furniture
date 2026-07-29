package com.example.furniture;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DataProcessingViewController
{
    @javafx.fxml.FXML
    private TableColumn<Furniture,Float> priceTC;
    @javafx.fxml.FXML
    private TableColumn<Furniture,Float> discountTC;
    @javafx.fxml.FXML
    private TableView<Furniture> furnitureTableView;
    @javafx.fxml.FXML
    private TextField priceFilterTF;
    @javafx.fxml.FXML
    private TableColumn<Furniture,String> descrptionTC;
    @javafx.fxml.FXML
    private TableColumn<Furniture,Float> vatTC;
    @javafx.fxml.FXML
    private TableColumn<Furniture,String> typeTC;
    @javafx.fxml.FXML
    private TableColumn<Furniture,Boolean> importedTC;
    @javafx.fxml.FXML
    private ComboBox<String> furnitureTypeFilterCB;
    @javafx.fxml.FXML
    private AnchorPane mainpane;
    @javafx.fxml.FXML
    private TableColumn<Furniture,Integer> idTC;
    @javafx.fxml.FXML
    private CheckBox importedOnlyTF;

    @javafx.fxml.FXML
    public void initialize() {

        idTC.setCellValueFactory(new PropertyValueFactory<>("id"));
        descrptionTC.setCellValueFactory(new PropertyValueFactory<>("description"));
        priceTC.setCellValueFactory(new PropertyValueFactory<>("price"));
        discountTC.setCellValueFactory(new PropertyValueFactory<>("discount"));
        vatTC.setCellValueFactory(new PropertyValueFactory<>("vatPercenatge"));
        typeTC.setCellValueFactory(new PropertyValueFactory< >("type"));
        importedTC.setCellValueFactory(new PropertyValueFactory<>("imported"));
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("DataCreationViewYourId.fxml"));
        Node node = loader.load();
        mainpane.getChildren().setAll(node);

    }

    @javafx.fxml.FXML
    public void loadtableOA(ActionEvent actionEvent) {

        try {

            FileInputStream fis = new FileInputStream("Furiture.bin");
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true){
                try {
                    Furniture f = (Furniture) ois.readObject();
                    if (furnitureTypeFilterCB.getValue().equals(f.getType()) && f.getPrice() < Float.parseFloat(priceFilterTF.getText()) && importedOnlyTF.isSelected() == f.isImported()) {
                        furnitureTableView.getItems().add(f);

                        furnitureTableView.getItems().add(f);
                    }


                } catch (EOFException e ){
                    break;
                }


        }
        }catch (Exception e){
            e.printStackTrace();


    }
}
}