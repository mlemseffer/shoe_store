package com.shoestore;

import com.shoestore.model.Shoe;
import com.shoestore.repository.ShoeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(ShoeRepository shoeRepository) {
        return args -> {
            // Vérifier si des données existent déjà
            if (shoeRepository.count() == 0) {
                // Chaussures pour hommes
                shoeRepository.save(new Shoe(null, "Nike Air Max 90", "Nike", 129.99, 42, "Noir", 
                    "Sneakers iconiques avec coussin d'air visible pour un confort optimal", 15, null, Shoe.Category.HOMME));
                
                shoeRepository.save(new Shoe(null, "Adidas Ultraboost 22", "Adidas", 179.99, 43, "Blanc", 
                    "Chaussures de running avec technologie Boost pour un retour d'énergie maximal", 8, null, Shoe.Category.SPORT));
                
                shoeRepository.save(new Shoe(null, "Puma Suede Classic", "Puma", 79.99, 41, "Bleu", 
                    "Baskets classiques en daim avec style rétro intemporel", 20, null, Shoe.Category.CASUAL));
                
                // Chaussures pour femmes
                shoeRepository.save(new Shoe(null, "Nike Air Force 1", "Nike", 119.99, 38, "Blanc", 
                    "Baskets emblématiques avec design épuré et confortable", 12, null, Shoe.Category.FEMME));
                
                shoeRepository.save(new Shoe(null, "Adidas Stan Smith", "Adidas", 99.99, 37, "Vert", 
                    "Sneakers minimalistes et élégantes pour un look décontracté", 18, null, Shoe.Category.FEMME));
                
                shoeRepository.save(new Shoe(null, "New Balance 574", "New Balance", 89.99, 39, "Gris", 
                    "Chaussures rétro-running alliant style et confort au quotidien", 10, null, Shoe.Category.CASUAL));
                
                // Chaussures de sport
                shoeRepository.save(new Shoe(null, "Asics Gel-Kayano 29", "Asics", 169.99, 44, "Noir/Orange", 
                    "Chaussures de running avec technologie GEL pour absorber les chocs", 7, null, Shoe.Category.SPORT));
                
                shoeRepository.save(new Shoe(null, "Under Armour HOVR Phantom 3", "Under Armour", 139.99, 42, "Rouge", 
                    "Chaussures de training avec semelle HOVR pour retour d'énergie", 5, null, Shoe.Category.SPORT));
                
                // Chaussures formelles
                shoeRepository.save(new Shoe(null, "Clarks Desert Boot", "Clarks", 149.99, 43, "Marron", 
                    "Boots en cuir suédé pour un style élégant et décontracté", 6, null, Shoe.Category.FORMAL));
                
                shoeRepository.save(new Shoe(null, "Dr. Martens 1460", "Dr. Martens", 169.99, 41, "Noir", 
                    "Boots iconiques en cuir avec semelle coussinée d'air", 9, null, Shoe.Category.FORMAL));
                
                // Chaussures pour enfants
                shoeRepository.save(new Shoe(null, "Nike Air Max SC", "Nike", 69.99, 35, "Rose", 
                    "Baskets légères et confortables pour les enfants actifs", 14, null, Shoe.Category.ENFANT));
                
                shoeRepository.save(new Shoe(null, "Adidas Superstar Kids", "Adidas", 59.99, 36, "Blanc/Noir", 
                    "Baskets iconiques adaptées aux plus jeunes", 11, null, Shoe.Category.ENFANT));
                
                // Quelques articles en rupture de stock
                shoeRepository.save(new Shoe(null, "Jordan Retro 1 High", "Nike", 189.99, 42, "Rouge/Noir", 
                    "Sneakers légendaires Jordan pour les collectionneurs", 0, null, Shoe.Category.HOMME));
                
                shoeRepository.save(new Shoe(null, "Converse Chuck Taylor All Star", "Converse", 64.99, 40, "Blanc", 
                    "Baskets montantes classiques en toile", 3, null, Shoe.Category.CASUAL));
                
                shoeRepository.save(new Shoe(null, "Vans Old Skool", "Vans", 74.99, 39, "Noir/Blanc", 
                    "Sneakers de skateboard au style iconique", 16, null, Shoe.Category.CASUAL));
                
                System.out.println("Base de données initialisée avec des données de test !");
            }
        };
    }
}
