package com.example.produits.web;

import com.example.produits.entities.Product;
import com.example.produits.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@AllArgsConstructor
public class ProductController {
    private ProductRepository productRepository;
    @GetMapping("/index")
    private  String index(Model model){
        List<Product >products = productRepository.findAll();
        model.addAttribute("products",products);
        return "products";
    }
    @GetMapping("/delete")
    private String delete(@RequestParam(name = "id") Long id){
        productRepository.deleteById(id);
        return "redirect:/index";
    }
    @GetMapping("/")
    private String home(){
        return "redirect:/index";
    }
    @GetMapping("/newproduct")
    private String add(Model model){
        model.addAttribute("product",new Product());
        return "new-product";
    }

}
