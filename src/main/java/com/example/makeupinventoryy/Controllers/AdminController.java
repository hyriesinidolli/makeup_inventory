package com.example.makeupinventoryy.Controllers;

import com.example.makeupinventoryy.Model.Category;
import com.example.makeupinventoryy.Model.Supplier;
import com.example.makeupinventoryy.Services.CategoryService;
import com.example.makeupinventoryy.Services.ProductService;
import com.example.makeupinventoryy.Services.SupplierService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final SupplierService supplierService;

    public AdminController(ProductService productService,
                           CategoryService categoryService,
                           SupplierService supplierService) {
        this.productService = productService;
        this.categoryService = categoryService;
        this.supplierService = supplierService;
    }

    // DASHBOARD
    @GetMapping
    public String dashboard(Model model){
        Map<String, Object> stats = new HashMap<>();
        stats.put("products", productService.getAllProducts().size());
        stats.put("categories", categoryService.getAllCategories().size());
        stats.put("suppliers", supplierService.getAllSuppliers().size());
        model.addAttribute("stats", stats);
        model.addAttribute("pageTitle", "Dashboard");
        return "dashboard_full";
    }

    // PRODUCTS view (mbushet me JS përmes /api/products)
    @GetMapping("/products")
    public String products(Model model){
        model.addAttribute("pageTitle", "Products");
        return "products_full";
    }

    // CATEGORIES view (form server-side)
    @GetMapping("/categories")
    public String categories(Model model){
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("pageTitle", "Categories");
        return "categories_full";
    }
    @PostMapping("/categories")
    public String addCategory(@RequestParam String name){
        Category c = new Category();
        c.setName(name);
        categoryService.saveCategory(c);
        return "redirect:/admin/categories";
    }
    @GetMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);
        return "redirect:/admin/categories";
    }

    // SUPPLIERS view (form server-side)
    @GetMapping("/suppliers")
    public String suppliers(Model model){
        model.addAttribute("suppliers", supplierService.getAllSuppliers());
        model.addAttribute("pageTitle", "Suppliers");
        return "suppliers_full";
    }
    @PostMapping("/suppliers")
    public String addSupplier(@RequestParam String name,
                              @RequestParam(required=false) String email,
                              @RequestParam(required=false) String phone){
        Supplier s = new Supplier();
        s.setName(name);
        s.setEmail(email);
        s.setPhone(phone);
        supplierService.saveSupplier(s);
        return "redirect:/admin/suppliers";
    }
    @GetMapping("/suppliers/delete/{id}")
    public String deleteSupplier(@PathVariable Long id){
        supplierService.deleteSupplier(id);
        return "redirect:/admin/suppliers";
    }

    // LOGIN view
    @GetMapping("/login")
    public String loginView(){
        return "login";
    }
}