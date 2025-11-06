package ua.edu.ucu.apps.week8seminar.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "flowers")
public class Flower {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    public Flower(String rose, String red, int par, boolean par1) {
    }
    @Column(name = "flowerType")
    private String flowerType;
    @Column(name = "flowerColor")
    private String flowerColor;
    private double price;
    private boolean avaliable;



    
}
