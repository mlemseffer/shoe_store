package com.shoestore.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "shoes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Shoe {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Le nom est obligatoire")
    @Size(min = 2, max = 100, message = "Le nom doit contenir entre 2 et 100 caractères")
    private String name;
    
    @NotBlank(message = "La marque est obligatoire")
    private String brand;
    
    @NotNull(message = "Le prix est obligatoire")
    @DecimalMin(value = "0.0", inclusive = false, message = "Le prix doit être positif")
    private Double price;
    
    @NotNull(message = "La taille est obligatoire")
    @Min(value = 35, message = "La taille minimum est 35")
    @Max(value = 50, message = "La taille maximum est 50")
    private Integer size;
    
    @NotBlank(message = "La couleur est obligatoire")
    private String color;
    
    @Column(length = 1000)
    private String description;
    
    @NotNull(message = "Le stock est obligatoire")
    @Min(value = 0, message = "Le stock ne peut pas être négatif")
    private Integer stock;
    
    private String imageUrl;
    
    @Enumerated(EnumType.STRING)
    private Category category;
    
    public enum Category {
        HOMME, FEMME, ENFANT, SPORT, CASUAL, FORMAL
    }
}
