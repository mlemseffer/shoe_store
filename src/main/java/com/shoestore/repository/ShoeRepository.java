package com.shoestore.repository;

import com.shoestore.model.Shoe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShoeRepository extends JpaRepository<Shoe, Long> {
    List<Shoe> findByCategory(Shoe.Category category);
    List<Shoe> findByBrand(String brand);
    List<Shoe> findByNameContainingIgnoreCase(String name);
    List<Shoe> findByPriceBetween(Double minPrice, Double maxPrice);
}
