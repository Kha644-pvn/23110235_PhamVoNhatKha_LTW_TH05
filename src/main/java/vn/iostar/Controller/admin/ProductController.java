package vn.iostar.Controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import vn.iostar.Repository.ProductRepository;

@Controller
public class ProductController {

    @Autowired
    private ProductRepository productRepository; // ✅ Dùng Autowired

    @GetMapping("/views/admin/products")
    public String listProducts(Model model) {
        model.addAttribute("products", productRepository.findAll());
        return "views/admin/products/searchpaging"; // ✅ file HTML phải tồn tại
    }
}
