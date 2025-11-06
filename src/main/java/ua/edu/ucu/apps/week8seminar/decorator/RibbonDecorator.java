package ua.edu.ucu.apps.week8seminar.decorator;


public class RibbonDecorator extends AbstractDecorator {
    public RibbonDecorator(Item item) {
        super(item);
    }
    
    @Override
    public double getPrice() {
        return super.getPrice() + 40;
    }
    
    @Override
    public String getDescription() {
        return super.getDescription() + " with ribbon";
    }
}