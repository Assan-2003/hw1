package com.example.hw1int.controller;

import com.example.hw1int.db.DBManager;
import com.example.hw1int.entity.Product;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    // Главная страница со всеми товарами
    @GetMapping("/")
    public String getMainPage(Model model) {
        model.addAttribute("products", DBManager.getAllProducts());
        return "main";
    }

    // Страница с деталями продукта
    @GetMapping("/details/{id}")
    public String getProductDetails(@PathVariable("id") Long id, Model model) {
        Product product = DBManager.getProductById(id);
        if (product != null) {
            model.addAttribute("product", product);
            return "details-car"; // или создайте details-product.html
        }
        return "redirect:/";
    }

    // Страница добавления продукта
    @GetMapping("/add-product")
    public String showAddProductForm(Model model) {
        model.addAttribute("product", new Product(null, "", "", "", "", 0.0, ""));
        return "add-product"; // создайте add-product.html
    }

    @PostMapping("/add-product")
    public String addProduct(@ModelAttribute Product product) {
        DBManager.addProduct(product);
        return "redirect:/";
    }

    // Страница редактирования продукта
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Product product = DBManager.getProductById(id);
        if (product != null) {
            model.addAttribute("product", product);
            return "edit-product"; // создайте edit-product.html
        }
        return "redirect:/";
    }

    @PostMapping("/update")
    public String updateProduct(@ModelAttribute Product product) {
        DBManager.updateProduct(product);
        return "redirect:/";
    }

    // Удаление продукта
    @GetMapping("/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        DBManager.deleteProductById(id);
        return "redirect:/";
    }
}