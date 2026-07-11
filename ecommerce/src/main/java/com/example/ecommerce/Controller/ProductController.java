package com.example.ecommerce.Controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.ecommerce.Model.CategoryModel;
import com.example.ecommerce.Model.ProductModel;
import com.example.ecommerce.Repository.CategoryRepo;
import com.example.ecommerce.Repository.ProductRepo;

@Controller
public class ProductController {

	
@Autowired
ProductRepo productRepo;

@Autowired
CategoryRepo categoryRepo;

@PostMapping("/saveProduct")
public  String saveproduct(@ModelAttribute("product") ProductModel 
		product, Model model,@ModelAttribute("categoryId")
Long categoryId ,@RequestParam("imageFile") MultipartFile file) throws IOException {
	
	// Check if the product already exists
	if (productRepo.findByProductName(product.getProductName()) != null) {
		model.addAttribute("error", "Product already exists.");
		return "/admin/addproduct";
	}

	// Set the category for the product
	CategoryModel category = categoryRepo.findById(categoryId).orElse(null);
	if (category == null) {
		model.addAttribute("error", "Category not found.");
		return "redirect:/addproduct";
	}
	product.setCategory(category);

	
	  // Image Name Set
    if (!file.isEmpty()) {
    	String fileName = file.getOriginalFilename();

        Path uploadPath = Paths.get("uploads");

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        Files.copy(file.getInputStream(),
                   uploadPath.resolve(fileName));

        product.setImage(fileName);
        
    }
    
	// Save the product to the database
	productRepo.save(product);
	model.addAttribute("success", "Product added successfully.");
	return "redirect:/addproduct";
}

@GetMapping("/admin/editproduct/{id}")
public String editProduct(@PathVariable Long id, Model model) {
	ProductModel product = productRepo.findById(id).orElse(null);

	if (product == null) {
		model.addAttribute("error", "Product not found.");
		return "redirect:/manageproduct";
	}
	model.addAttribute("product", product);
	model.addAttribute("categories", categoryRepo.findAll());

	return "/admin/editproduct";
}

@PostMapping("/admin/updateproduct")
public String updateProduct(@ModelAttribute("product") ProductModel product, Model model,@ModelAttribute("categoryId")
Long categoryId ,@RequestParam("imageFile") MultipartFile file) throws IOException {
	
	// Set the category for the product
	CategoryModel category = categoryRepo.findById(categoryId).orElse(null);
	if (category == null) {
		model.addAttribute("error", "Category not found.");
		return "redirect:/manageproduct";
	}
	product.setCategory(category);

	// Image Name Set
	String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

	Path uploadPath = Paths.get("uploads");

	if (!Files.exists(uploadPath)) {
	    Files.createDirectories(uploadPath);
	}

	Files.copy(
	    file.getInputStream(),
	    uploadPath.resolve(fileName)
	);

	product.setImage(fileName);
	
	// Save the updated product to the database
	productRepo.save(product);
	model.addAttribute("success", "Product updated successfully.");
	return "redirect:/viewproducts";
}


}
