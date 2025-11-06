package ua.edu.ucu.apps.week8seminar.decorator;


public class BasketDecorator extends AbstractDecorator {
    public BasketDecorator(Item item) {
        super(item);
    }
    
    @Override
    public double getPrice() {
        return super.getPrice() + 4;
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " in basket";
    }
}
