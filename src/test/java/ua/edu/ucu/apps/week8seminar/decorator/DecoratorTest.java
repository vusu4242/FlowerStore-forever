package ua.edu.ucu.apps.week8seminar.decorator;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DecoratorTest {
    
    @Test
    void testRibbonDecorator() {
        Item flower = new FlowerItem("Rose", 100);
        Item decoratedFlower = new RibbonDecorator(flower);
        
        assertEquals(140, decoratedFlower.getPrice());
        assertTrue(decoratedFlower.getDescription().contains("with ribbon"));
    }
    
    @Test
    void testMultipleDecorators() {
        Item flower = new FlowerItem("Rose", 100);
        Item decorated = new RibbonDecorator(
                            new BasketDecorator(
                                new PaperDecorator(flower)));
        
        assertEquals(203, decorated.getPrice()); // 100 + 13 + 50 + 40
        assertTrue(decorated.getDescription().contains("wrapped in paper"));
        assertTrue(decorated.getDescription().contains("in basket"));
        assertTrue(decorated.getDescription().contains("with ribbon"));
    }
    
    @Test
    void testBasketDecorator() {
        Item flower = new FlowerItem("Tulip", 50);
        Item decoratedFlower = new BasketDecorator(flower);
        
        assertEquals(100, decoratedFlower.getPrice());
        assertTrue(decoratedFlower.getDescription().contains("in basket"));
    }
}
