package com.shoestore.controller;

import com.shoestore.model.Shoe;
import com.shoestore.service.ShoeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/")
public class ShoeController {
    
    @Autowired
    private ShoeService shoeService;
    
    @GetMapping
    public String home(Model model) {
        List<Shoe> shoes = shoeService.getAllShoes();
        model.addAttribute("shoes", shoes);
        model.addAttribute("categories", Shoe.Category.values());
        return "index";
    }
    
    @GetMapping("/shoes")
    public String listShoes(@RequestParam(required = false) String category,
                           @RequestParam(required = false) String search,
                           Model model) {
        List<Shoe> shoes;
        
        if (search != null && !search.isEmpty()) {
            shoes = shoeService.searchShoes(search);
        } else if (category != null && !category.isEmpty()) {
            shoes = shoeService.getShoesByCategory(Shoe.Category.valueOf(category));
        } else {
            shoes = shoeService.getAllShoes();
        }
        
        model.addAttribute("shoes", shoes);
        model.addAttribute("categories", Shoe.Category.values());
        return "shoes";
    }
    
    @GetMapping("/shoes/{id}")
    public String shoeDetail(@PathVariable Long id, Model model) {
        Shoe shoe = shoeService.getShoeById(id)
                .orElseThrow(() -> new RuntimeException("Chaussure non trouvée"));
        model.addAttribute("shoe", shoe);
        return "shoe-detail";
    }
    
    @GetMapping("/admin/shoes")
    public String adminShoes(Model model) {
        List<Shoe> shoes = shoeService.getAllShoes();
        model.addAttribute("shoes", shoes);
        return "admin/shoes";
    }
    
    @GetMapping("/admin/shoes/new")
    public String newShoeForm(Model model) {
        model.addAttribute("shoe", new Shoe());
        model.addAttribute("categories", Shoe.Category.values());
        return "admin/shoe-form";
    }
    
    @GetMapping("/admin/shoes/edit/{id}")
    public String editShoeForm(@PathVariable Long id, Model model) {
        Shoe shoe = shoeService.getShoeById(id)
                .orElseThrow(() -> new RuntimeException("Chaussure non trouvée"));
        model.addAttribute("shoe", shoe);
        model.addAttribute("categories", Shoe.Category.values());
        return "admin/shoe-form";
    }
    
    @PostMapping("/admin/shoes/save")
    public String saveShoe(@Valid @ModelAttribute Shoe shoe, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("categories", Shoe.Category.values());
            return "admin/shoe-form";
        }
        shoeService.saveShoe(shoe);
        return "redirect:/admin/shoes";
    }
    
    @GetMapping("/admin/shoes/delete/{id}")
    public String deleteShoe(@PathVariable Long id) {
        shoeService.deleteShoe(id);
        return "redirect:/admin/shoes";
    }
}
