package lorenzopellegrini.esercizio5febbraio.repositories;

import lorenzopellegrini.esercizio5febbraio.entities.Pizza;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PizzaRepo extends JpaRepository<Pizza, Long> {
    //contratto firmato. Spring ora crea i vari save findbyid saveall..


    List<Pizza> FindByPriceGreaterThan(double price);


}
