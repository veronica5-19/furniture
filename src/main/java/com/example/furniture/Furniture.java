package com.example.furniture;

import java.io.Serializable;

public class Furniture implements Serializable {
    //fields: ID, description,  type, price, discountPercentage, vatPercentage, isImported


    private final int furnitureId;
    private  String description , type;
    private float price,discountpercentage,vatpercentage;
    private final boolean imported;


    public Furniture(int furnitureId, boolean imported, float vatpercentage, float discountpercentage, float price, String type, String description) {
        this.furnitureId = furnitureId;
        this.imported = imported;
        this.vatpercentage = vatpercentage;
        this.discountpercentage = discountpercentage;
        this.price = price;
        this.type = type;
        this.description = description;
    }

    public int getFurnitureId() {
        return furnitureId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public float getDiscountpercentage() {
        return discountpercentage;
    }

    public void setDiscountpercentage(float discountpercentage) {
        this.discountpercentage = discountpercentage;
    }

    public float getVatpercentage() {
        return vatpercentage;
    }

    public void setVatpercentage(float vatpercentage) {
        this.vatpercentage = vatpercentage;
    }

    public boolean isImported() {
        return imported;
    }

    @Override
    public String toString() {
        return "Furniture{" +
                "furnitureId=" + furnitureId +
                ", description='" + description + '\'' +
                ", type='" + type + '\'' +
                ", price=" + price +
                ", discountpercentage=" + discountpercentage +
                ", vatpercentage=" + vatpercentage +
                ", imported=" + imported +
                '}';
    }

    public float getbillamount(){
        float discountPercentagePrice = price * discountpercentage;
        float vatPercentageamount = (price- discountPercentagePrice) * vatpercentage;
        float billAmount = price - discountPercentagePrice + vatPercentageamount;
        return billAmount;


    }
}
