package lorenzopellegrini.esercizio5febbraio.entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lorenzopellegrini.esercizio5febbraio.repositories.MenuItem;

@Entity
@Table(name = "topping")
@Data

@NoArgsConstructor
@AllArgsConstructor
public class Topping implements MenuItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private double price;

    private int calories;

    public Topping(String name, double price, int calories) {
        this.name = name;
        this.price = price;
        this.calories = calories;
    }


}
