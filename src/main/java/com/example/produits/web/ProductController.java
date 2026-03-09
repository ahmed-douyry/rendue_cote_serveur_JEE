package com.example.produits.web;

import com.example.produits.entities.Product;
import com.example.produits.repositories.ProductRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@AllArgsConstructor
public class ProductController {
    private ProductRepository productRepository;
    @GetMapping("/user/index")
    private  String index(Model model){
        List<Product >products = productRepository.findAll();
        model.addAttribute("products",products);
        return "products";
    }
    @GetMapping("/admin/delete")
    private String delete(@RequestParam(name = "id") Long id){
        productRepository.deleteById(id);
        return "redirect:/user/index";
    }
    @GetMapping("/")
    private String home(){
        return "redirect:/user/index";
    }
    @GetMapping("/admin/newproduct")
    private String add(Model model){
        model.addAttribute("product",new Product());
        return "new-product";
    }
    @PostMapping("/admin/saveProduct")
    private  String saveProduct(@Valid  Product product , BindingResult bindingResult){
        if (bindingResult.hasErrors()) return "new-product";
        productRepository.save(product);
        return "redirect:/user/index";
    }

}
