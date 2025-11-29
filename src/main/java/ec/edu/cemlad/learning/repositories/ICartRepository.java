package ec.edu.cemlad.learning.repositories;

import ec.edu.cemlad.learning.entities.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICartRepository extends JpaRepository<Cart,Integer> {
}
