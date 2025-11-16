package com.shoestore.service;

import com.shoestore.model.Shoe;
import com.shoestore.repository.ShoeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ShoeService {
    
    @Autowired
    private ShoeRepository shoeRepository;
    
    public List<Shoe> getAllShoes() {
        return shoeRepository.findAll();
    }
    
    public Optional<Shoe> getShoeById(Long id) {
        return shoeRepository.findById(id);
    }
    
    public Shoe saveShoe(Shoe shoe) {
        return shoeRepository.save(shoe);
    }
    
    public void deleteShoe(Long id) {
        shoeRepository.deleteById(id);
    }
    
    public List<Shoe> getShoesByCategory(Shoe.Category category) {
        return shoeRepository.findByCategory(category);
    }
    
    public List<Shoe> getShoesByBrand(String brand) {
        return shoeRepository.findByBrand(brand);
    }
    
    public List<Shoe> searchShoes(String query) {
        return shoeRepository.findByNameContainingIgnoreCase(query);
    }
    
    public List<Shoe> getShoesByPriceRange(Double minPrice, Double maxPrice) {
        return shoeRepository.findByPriceBetween(minPrice, maxPrice);
    }
}
