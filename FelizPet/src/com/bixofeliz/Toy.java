package com.bixofeliz;

public class Toy {
    private int id;
    private String name;
    private String desc;
    private double price;
    private String imagePath;

    public Toy(int id, String name, String desc, double price, String imagePath){
        this.id = id; this.name = name; this.desc = desc; this.price = price; this.imagePath = imagePath;
    }
    public int getId(){return id;}
    public String getName(){return name;}
    public String getDesc(){return desc;}
    public double getPrice(){return price;}
    public String getImagePath(){return imagePath;}
    @Override public String toString(){ return name + " - R$ " + String.format("%.2f", price); }
}
