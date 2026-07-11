package com.example.ecommerce.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.ecommerce.Model.CategoryModel;
import com.example.ecommerce.Repository.CategoryRepo;

@Controller
public class CategoryController {

@Autowired
CategoryRepo categoryRepo;

@PostMapping("/savecategory")
public String savecategory(@ModelAttribute("category") CategoryModel category,Model model)
{
	
	//duplicate category check
	if (categoryRepo.existsByCatname(category.getCatname())) {
        model.addAttribute("error", "Category already exists.");
        return "/admin/addcategory";
    }

	//save category to database
	categoryRepo.save(category);
	model.addAttribute("success", "Category added successfully.");
	return "/admin/addcategory";

}

@GetMapping("/editcategory/{id}")
public String editCategory(@PathVariable Long id, Model model) {

    CategoryModel category = categoryRepo.findById(id).orElse(null);

    
    if (category == null) {
        model.addAttribute("error", "Category not found.");
        return "redirect:/admin/managecategory";
    }
    model.addAttribute("category", category);

    return "/admin/editcategory";
}


@PostMapping("/updatecategory")
public String updateCategory(@ModelAttribute("category") CategoryModel category) {

    categoryRepo.save(category);

    return "redirect:/managecategory";
}

@GetMapping("/deletecategory/{id}")
public String deleteCategory(@PathVariable Long id, Model model) {
	CategoryModel category = categoryRepo.findById(id).orElse(null);

	if (category == null) {
		model.addAttribute("error", "Category not found.");
		return "redirect:/managecategory";
	}

	categoryRepo.delete(category);
	model.addAttribute("success", "Category deleted successfully.");

	return "redirect:/managecategory";

}

}