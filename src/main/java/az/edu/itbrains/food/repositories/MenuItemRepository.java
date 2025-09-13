package az.edu.itbrains.food.repositories;

import az.edu.itbrains.food.models.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface MenuItemRepository extends JpaRepository<MenuItem,Long> {

}
