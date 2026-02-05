package lorenzopellegrini.esercizio5febbraio.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lorenzopellegrini.esercizio5febbraio.repositories.MenuItem;
import org.springframework.data.annotation.Id;

@Entity
@Table(name = "drink")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Drink implements MenuItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String name;


    private double price;


    private int calories;

    public Drink(int calories, String name, double price) {
        this.calories = calories;
        this.name = name;
        this.price = price;
    }
}
