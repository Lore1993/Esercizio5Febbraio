package lorenzopellegrini.esercizio5febbraio.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Pizza {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private double price;
    private int calories;

    @ManyToMany(cascade = CascadeType.MERGE)
    @JoinTable(
            name = "pizza_topping", //Nome tabella intermedia
            joinColumns = @JoinColumn(name = "pizza_id"), // FKversolapizza
            inverseJoinColumns = @JoinColumn(name = "topping_id") // FKverso topping
    )
    private List<Topping> toppings = new ArrayList<>();

    public Pizza(String name, double price, int calories) {
        this.name = name;
        this.price = price;
        this.calories = calories;
        this.toppings = new ArrayList<>();
    }

    public void addTopping(Topping topping) {
        this.toppings.add(topping);
        this.price += topping.getPrice();
        this.calories += topping.getCalories();
    }


}