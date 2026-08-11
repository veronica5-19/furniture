package com.example.furniture;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.io.*;

public class DataCreationViewController
{
    @javafx.fxml.FXML
    private TextField vatpercentageTF;
    @javafx.fxml.FXML
    private CheckBox importedTF;
    @javafx.fxml.FXML
    private TextField priceTF;
    @javafx.fxml.FXML
    private ComboBox<String> typeCB;
    @javafx.fxml.FXML
    private AnchorPane mainpane;
    @javafx.fxml.FXML
    private TextField descriptionTF;
    @javafx.fxml.FXML
    private TextField discountpercentageTF;
    @javafx.fxml.FXML
    private TextField furnituireIdTF;

    @javafx.fxml.FXML
    public void initialize() {

        typeCB.getItems().addAll("Chair","Table","Bed","Cabinet");
    }

    @javafx.fxml.FXML
    public void validateandaddButtonOA(ActionEvent actionEvent) {

        Alert a = new Alert(Alert.AlertType.ERROR);


        if(importedTF.isSelected() && Float.parseFloat(vatpercentageTF.getText()) >= 20 ){
            a.setContentText("if iteam is imported then vat percentage must be equal or more than 20");
            a.showAndWait();


        }
        if(Float.parseFloat(vatpercentageTF.getText()) < 10 && Float.parseFloat(vatpercentageTF.getText())%5 != 0){
            a.setContentText("vat percenatge must be equal or more than 10 and muply into 5");
            a.showAndWait();


        }


        Furniture fur = new Furniture(
                Integer.parseInt(furnituireIdTF.getText()),
                importedTF.isSelected(),
                Float.parseFloat(vatpercentageTF.getText()),
                Float.parseFloat(discountpercentageTF.getText()),
                Float.parseFloat(priceTF.getText()),
                typeCB.getValue(),
                descriptionTF.getText()
        );


        File f = new File("Furniture.bin");
        FileOutputStream fos;
        ObjectOutputStream oos;


        try{
            if(f.exists()){
                fos = new FileOutputStream(f,true);
                oos = new ObjectOutputStream(fos);
            }
            else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
        }
            oos.writeObject(f);
            oos.close();

        }
        catch (Exception e){
            e.printStackTrace();
        }


    }

    @javafx.fxml.FXML
    public void dataProcessingButtonOA(ActionEvent actionEvent) throws IOException {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("DataProcessingViewYourId.fxml"));
        Node node = loader.load();
        mainpane.getChildren().setAll(node);


    }
}