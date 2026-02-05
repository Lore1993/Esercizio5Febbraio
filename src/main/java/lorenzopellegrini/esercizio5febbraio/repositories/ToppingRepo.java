package lorenzopellegrini.esercizio5febbraio.repositories;

import lorenzopellegrini.esercizio5febbraio.entities.Topping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ToppingRepo extends JpaRepository<Topping, Long> {
    Optional<Topping> findByName(String Name);


    List<Topping> findByPriceLessThan(double price);
}
