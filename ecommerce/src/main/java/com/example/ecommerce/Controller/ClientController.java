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

import com.example.ecommerce.Model.AddressModel;
import com.example.ecommerce.Model.ClientModel;
import com.example.ecommerce.Model.ProductModel;
import com.example.ecommerce.Repository.AddressRepo;
import com.example.ecommerce.Repository.ClientRepo;
import com.example.ecommerce.Repository.ProductRepo;
import com.example.ecommerce.util.EmailUtil;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class ClientController {

	@Autowired
	ClientRepo clientRepo;
	
	@Autowired
	EmailUtil emailUtil;
	
	@Autowired
	AddressRepo addressRepo;
	
	
	
@GetMapping("/")
public String home()
{
	return"index";
}

@GetMapping("/contact")
public String contact()
{
	return"contact";
}

@GetMapping("/about")
public String about()
{
	return"about";
}


@GetMapping("/shop")
public String shop()
{
	return"shop";
}




@GetMapping("/register")
public String register(Model model)
{
	model.addAttribute("client", new ClientModel());
	return"register";
}

@PostMapping("/register")
public String registerClient(@ModelAttribute("client") ClientModel client)
{
	// Save the client to the database (you can implement this logic)
	client.setRole("USER"); // Set the role to "USER"
	clientRepo.save(client);
	emailUtil.sendEmail(
		    client.getEmail(),
		    "🎉 Welcome to ShopKart - Registration Successful",
		    
		    "Dear " + client.getName() + ",\n\n"
		    + "Welcome to ShopKart!\n\n"
		    + "🎉 Your account has been created successfully.\n\n"
		    + "Your Registration Details:\n"
		    + "----------------------------------------\n"
		    + "👤 Name   : " + client.getName() + "\n"
		    + "📧 Email  : " + client.getEmail() + "\n"
		    + "🏙️ City   : " + client.getCity() + "\n"
		    + "📱 Mobile : " + client.getMobile() + "\n"
		    + "----------------------------------------\n\n"
		    + "You can now log in and start shopping from our website.\n\n"
		    + "We offer:\n"
		    + "✔ High Quality Products\n"
		    + "✔ Secure Payments\n"
		    + "✔ Fast Delivery\n"
		    + "✔ 24/7 Customer Support\n\n"
		    + "Thank you for choosing ShopKart.\n"
		    + "We hope you have a wonderful shopping experience!\n\n"
		    + "Best Regards,\n"
		    + "ShopKart Team\n"
		    + "📧 support@shopkart.com\n"
		    + "🌐 www.shopkart.com"
		);
	return"redirect:/login";
}

@GetMapping("/login")
public String Login() {
	return "login";
}

@PostMapping("/login")
public String check(@RequestParam String email,@RequestParam  String password,HttpSession session,Model model)
{
	ClientModel client=clientRepo.findByEmail(email);//for checking email exist or not
	
	 // Email check
    if (client == null) {
        model.addAttribute("error", "Email does not exist!");
        return "login";
    }
  

    // Password check
    if (!client.getPassword().equals(password)) {
        model.addAttribute("error", "Invalid Password!");
        return "login";
    }
    
   
    //ELSE PASSWORD AND EMAIL dono shi hai to userdashboard pr jayega
    session.setAttribute("loggedInUser", client);
    
 

   
    // Role Wise Redirect because user or admin same login page pr login karenge
    
    if ("ADMIN".equalsIgnoreCase(client.getRole())) {
        return "redirect:/admindash";
    } else {
        return "redirect:/userdash";
    }
}

@GetMapping("/logout")
public String logout(HttpSession session) {

    session.invalidate();   // Session destroy

    return "redirect:/login";
}

//user dashboard pr tbhi jayega jab session me usr ho
@GetMapping("/userdash")
public String userDashboard(HttpSession session,HttpServletResponse response) {

	//session se user ka data le rahe hai
    ClientModel client = (ClientModel) session.getAttribute("loggedInUser");

    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);
    if (client == null) {
        return "redirect:/login";
    }
    // Check if the user has the "USER" role
    if (!"USER".equals(client.getRole())) {
        return "redirect:/login";
    }
    
    return "user/userdash";
}


//without session check not allowed to access user dashboard

//isme normal user admin dashboard access nahi kar payega
@GetMapping("/admindash")
public String adminDashboard(HttpSession session,HttpServletResponse response) {

    ClientModel client = (ClientModel) session.getAttribute("loggedInUser");

    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
    response.setHeader("Pragma", "no-cache");
    response.setDateHeader("Expires", 0);

    if (client == null) {
        return "redirect:/login";
    }

    if (!"ADMIN".equalsIgnoreCase(client.getRole())) {
        return "redirect:/userdash";
    }

    return "admin/admindash";
}

@GetMapping("/profile")
public String profile(HttpSession session) {

    if(session.getAttribute("loggedInUser")==null){
        return "redirect:/login";
    }

    return "user/profile";
}

@GetMapping("/cart")
public String cart(HttpSession session) {

    if(session.getAttribute("loggedInUser")==null){
        return "redirect:/login";
    }

    return "user/cart";
}

@GetMapping("/wishlist")
public String wishlist(HttpSession session) {

    if(session.getAttribute("loggedInUser")==null){
        return "redirect:/login";
    }

    return "user/wishlist";
}

@GetMapping("/orders")
public String orders(HttpSession session) {

    if(session.getAttribute("loggedInUser")==null){
        return "redirect:/login";
    }

    return "user/orders";
}

/*
@GetMapping("/address")
public String address(HttpSession session) {

    if(session.getAttribute("loggedInUser")==null){
        return "redirect:/login";
    }

    return "user/address";
}
*/

@GetMapping("/address")
public String addressPage(Model model )
{
	model.addAttribute("address", new AddressModel());
	return "user/address";
	
}

@PostMapping("/address")
public String addresspage(@ModelAttribute("address") AddressModel address, Model model) {
	addressRepo.save(address);
	return "redirect:/address"; // Redirect to the address page after saving
}



@GetMapping("/password")
public String password(HttpSession session) {

    if(session.getAttribute("loggedInUser")==null){
        return "redirect:/login";
    }

    return "user/password";
}

@GetMapping("/editprofile/{id}")
public String editProfile(@PathVariable Long id, Model model) {

    ClientModel client = clientRepo.findById(id).orElse(null);

    model.addAttribute("client", client);

    return "user/editprofile";
}

@PostMapping("/updateprofile")
public String updateProfile(@ModelAttribute ClientModel client,
                            HttpSession session) {

    // Database se original user nikalo
    ClientModel dbUser = clientRepo.findById(client.getId()).orElse(null);

    if (dbUser == null) {
        return "redirect:/profile";
    }

    // Updated values set karo
    dbUser.setName(client.getName());
    dbUser.setPassword(client.getPassword());
    dbUser.setMobile(client.getMobile());

    // Database update
    clientRepo.save(dbUser);

    // Session update
    session.setAttribute("loggedInUser", dbUser);

    return "redirect:/profile";
}



}
