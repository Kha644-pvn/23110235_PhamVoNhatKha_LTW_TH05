package vn.iostar.Controller.admin;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import vn.iostar.Repository.ProductRepository;

@Controller
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository ProductRepository = null;

    @GetMapping("/views/admin/categories")
    public String listCategories(Model model) {
        model.addAttribute("products", ProductRepository.findAll());
        return "views/admin/categories"; // trỏ tới templates/views/admin/categories.html
    }
}
