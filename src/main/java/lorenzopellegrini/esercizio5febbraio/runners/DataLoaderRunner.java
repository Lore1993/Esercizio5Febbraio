package lorenzopellegrini.esercizio5febbraio.runners;

import lorenzopellegrini.esercizio5febbraio.entities.Drink;
import lorenzopellegrini.esercizio5febbraio.entities.Pizza;
import lorenzopellegrini.esercizio5febbraio.entities.Topping;
import lorenzopellegrini.esercizio5febbraio.repositories.DrinkRepository;
import lorenzopellegrini.esercizio5febbraio.repositories.PizzaRepo;
import lorenzopellegrini.esercizio5febbraio.repositories.ToppingRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class DataLoaderRunner implements CommandLineRunner {


    private final ToppingRepo toppingRepo;
    private final DrinkRepository drinkRepository;
    private final PizzaRepo pizzaRepo;
    private final ApplicationContext context;

    public DataLoaderRunner(
            ToppingRepo toppingRepo,
            DrinkRepository drinkRepository,
            PizzaRepo pizzaRepo,
            ApplicationContext context
    ) {
        this.toppingRepo = toppingRepo;
        this.drinkRepository = drinkRepository;
        this.pizzaRepo = pizzaRepo;
        this.context = context;
    }


    @Override
    public void run(String... args) throws Exception {


        //FASE 1: SALVA TOPPING

        System.out.println("SALVATAGGIO TOPPING...");

        Topping mozzarella = context.getBean("mozzarella", Topping.class);
        Topping pomodoro = context.getBean("pomodoro", Topping.class);
        Topping prosciutto = context.getBean("prosciutto", Topping.class);
        Topping funghi = context.getBean("funghi", Topping.class);
        Topping ananas = context.getBean("ananas", Topping.class);


        toppingRepo.save(mozzarella);
        toppingRepo.save(pomodoro);
        toppingRepo.save(prosciutto);
        toppingRepo.save(funghi);
        toppingRepo.save(ananas);

        System.out.println("Topping salvati nel DB!");

        // SALVA DRINK


        Drink cola = context.getBean("cola", Drink.class);
        Drink acqua = context.getBean("acqua", Drink.class);
        Drink birra = context.getBean("birra", Drink.class);

        drinkRepository.save(cola);
        drinkRepository.save(acqua);
        drinkRepository.save(birra);

        System.out.println("Drink salvati nel DB!");

        // COMPONI E SALVA PIZZE

        System.out.println("\n📌 SALVATAGGIO PIZZE...");

        Pizza margherita = context.getBean("margherita", Pizza.class);
        Pizza capricciosa = context.getBean("capricciosa", Pizza.class);
        Pizza hawai = context.getBean("haway", Pizza.class);


        margherita.addTopping(mozzarella);
        margherita.addTopping(pomodoro);

        capricciosa.addTopping(mozzarella);
        capricciosa.addTopping(pomodoro);
        capricciosa.addTopping(prosciutto);
        capricciosa.addTopping(funghi);

        hawai.addTopping(mozzarella);
        hawai.addTopping(pomodoro);
        hawai.addTopping(prosciutto);
        hawai.addTopping(ananas);


        pizzaRepo.save(margherita);
        pizzaRepo.save(capricciosa);
        pizzaRepo.save(hawai);


        //  TEST QUERY
        double min = 1;
        double max = 5;

        List<Drink> drinks = drinkRepository.findDrinksInPriceRange(min, max);

        System.out.println("\n🍹 Drink tra €" + min + " e €" + max);
        drinks.forEach(d ->
                System.out.println(d.getName() + " - €" + d.getPrice()));
    }
}