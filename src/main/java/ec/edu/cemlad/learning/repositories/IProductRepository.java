package ec.edu.cemlad.learning.repositories;

import ec.edu.cemlad.learning.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProductRepository extends JpaRepository<Product, Integer> {
    //Optional<Product> findByCode(String code);
}