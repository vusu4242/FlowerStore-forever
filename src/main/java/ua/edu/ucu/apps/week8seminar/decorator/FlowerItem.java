package ua.edu.ucu.apps.week8seminar.decorator;


public class FlowerItem extends Item {
    private String name;
    private double price;
    
    public FlowerItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
    
    @Override
    public double getPrice() {
        return price;
    }
    
    @Override
    public String getDescription() {
        return name;
    }
}