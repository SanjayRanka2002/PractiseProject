package com.example.ecommerce.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.ecommerce.Model.CategoryModel;
import com.example.ecommerce.Model.ClientModel;
import com.example.ecommerce.Model.ProductModel;
import com.example.ecommerce.Repository.CategoryRepo;
import com.example.ecommerce.Repository.ClientRepo;
import com.example.ecommerce.Repository.ProductRepo;

@Controller
public class AdminController {
	
@Autowired
CategoryRepo categoryRepo;

@Autowired
ClientRepo clientRepo;

@Autowired
ProductRepo productRepo;

@GetMapping("/addcategory")
public String addCategory(Model model) {
	
	model.addAttribute("category", new CategoryModel());
	return "/admin/addcategory";

}

@GetMapping("/managecategory")
public String managecategory(Model model)
{

	List<CategoryModel> categories = categoryRepo.findAll();
	model.addAttribute("categories", categories);
	
return "/admin/managecategory";
}

@GetMapping("/users")
public String manageusers(Model model)
{
	List<ClientModel> users = clientRepo.findAll();
	model.addAttribute("users", users);
	return "/admin/users";
	
}

@GetMapping("/deleteuser/{id}")
public String delete(@PathVariable Long id, Model model) {
	ClientModel client = clientRepo.findById(id).orElse(null);
	if (client != null) {
		clientRepo.delete(client);
	}
	return "redirect:/users";
}

@GetMapping("/addproduct")
public String addproduct(Model model)
{
	  model.addAttribute("product", new ProductModel());
	  //yha se sari categories ko fetch krke addproduct page me bhej do taki dropdown me show ho sake
      model.addAttribute("categories", categoryRepo.findAll());
	  return "/admin/addproduct";
	
}

@GetMapping("/viewproducts")
public String viewproduct(Model model)
{
	List<ProductModel> products = productRepo.findAll();
	model.addAttribute("products", products);
	return "/admin/viewproducts";
}

@GetMapping("/deleteproduct/{id}")
public String deleteproduct(@PathVariable Long id, Model model) {
	ProductModel product = productRepo.findById(id).orElse(null);
	if (product != null) {
		productRepo.delete(product);
	}
	return "redirect:/viewproducts";

}

}