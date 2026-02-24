package dev.java.GeladeiraInteligente.Repository;

import dev.java.GeladeiraInteligente.Model.FoodItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface FoodItemRepository extends JpaRepository<FoodItem, Long> {
}
