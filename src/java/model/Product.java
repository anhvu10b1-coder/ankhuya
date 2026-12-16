/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author HUYNH BAO QUOC DUNG
 */
public class Product {
    int id;
    int id_category;
    String image;
    String name;
    double price;
    int quantity;
    boolean status;

    public Product(int id, int id_category, String image, String name, double price, int quantity, boolean status) {
        this.id = id;
        this.id_category = id_category;
        this.image = image;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getId_category() {
        return id_category;
    }

    public String getImage() {
        return image;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isStatus() {
        return status;
    }
    
}
