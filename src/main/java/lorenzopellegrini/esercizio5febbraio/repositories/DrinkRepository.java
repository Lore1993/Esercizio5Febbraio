package lorenzopellegrini.esercizio5febbraio.repositories;

import lorenzopellegrini.esercizio5febbraio.entities.Drink;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DrinkRepository extends JpaRepository<Drink, Long> {


    List<Drink> findByCaloriesLessThan(int calories);


    @Query("SELECT d FROM Drink d WHERE d.price BETWEEN :minPrice AND :maxPrice ORDER BY d.price ASC")
    List<Drink> findDrinksInPriceRange(
            @Param("minPrice") double minPrice,
            @Param("maxPrice") double maxPrice
    );
}