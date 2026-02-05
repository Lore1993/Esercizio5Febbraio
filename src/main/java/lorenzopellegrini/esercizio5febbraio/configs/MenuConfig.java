package lorenzopellegrini.esercizio5febbraio.configs;

import lorenzopellegrini.esercizio5febbraio.entities.Drink;
import lorenzopellegrini.esercizio5febbraio.entities.Pizza;
import lorenzopellegrini.esercizio5febbraio.entities.Topping;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class MenuConfig {


    @Bean
    public Topping mozzarella() {
        return new Topping("Mozzarella", 1.00, 50);
    }

    @Bean
    public Topping pomodoro() {
        return new Topping("Pomodoro", 0.50, 20);
    }

    @Bean
    public Topping prosciutto() {
        return new Topping("Prosciutto", 2.00, 80);
    }

    @Bean
    public Topping funghi() {
        return new Topping("Funghi", 1.50, 30);
    }

    @Bean
    public Topping ananas() {
        return new Topping("Ananas", 1.00, 40);
    }


    @Bean
    public Drink cola() {
        return new Drink(15, "Coca Cola", 1.50);
    }

    @Bean
    public Drink acqua() {
        return new Drink(0, "Acqua", 1.0);
    }

    @Bean
    public Drink birra() {
        return new Drink(400, "Birra", 2.50);
    }

    // ========== PIZZA BEANS ==========

    @Bean
    public Pizza margherita() {
        return new Pizza("Margherita", 5.00, 700);
    }

    @Bean
    public Pizza capricciosa() {
        return new Pizza("Capricciosa", 7.00, 900);
    }

    @Bean
    public Pizza hawai() {
        return new Pizza("hawai", 8.00, 950);
    }
}