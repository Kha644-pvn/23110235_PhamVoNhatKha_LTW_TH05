package vn.iostar.Controller.admin;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import jakarta.validation.Valid;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import vn.iostar.Entity.CategoryEntity;
import vn.iostar.Model.CategoryModel;
import vn.iostar.Service.ICategoryService;

@Controller
@RequestMapping("/admin/categories") // ✅ URL hiển thị trên trình duyệt
public class CategoryController {

    @Autowired
    private ICategoryService categoryService;

    // ✅ 1. Mở form thêm mới
    @GetMapping("/add")
    public String add(ModelMap model) {
        CategoryModel cateModel = new CategoryModel();
        cateModel.setIsEdit(false);
        model.addAttribute("category", cateModel);
        return "views/admin/categories/addOrEdit"; // ✅ Trỏ đúng file template
    }

    // ✅ 2. Lưu hoặc cập nhật
    @PostMapping("/saveOrUpdate")
    public ModelAndView saveOrUpdate(
            ModelMap model,
            @Valid @ModelAttribute("category") CategoryModel cateModel,
            BindingResult result) {

        if (result.hasErrors()) {
            return new ModelAndView("views/admin/categories/addOrEdit");
        }

        CategoryEntity entity = new CategoryEntity();
        BeanUtils.copyProperties(cateModel, entity);
        categoryService.save(entity);

        String message = cateModel.getIsEdit() ? "Category is edited!" : "Category is saved!";
        model.addAttribute("message", message);

        return new ModelAndView("forward:/admin/categories/searchpaginated", model);
    }

    // ✅ 3. Liệt kê toàn bộ danh mục (list cơ bản)
    @GetMapping("")
    public String list(ModelMap model) {
        List<CategoryEntity> list = categoryService.findAll();
        model.addAttribute("categories", list);
        return "views/admin/categories/list";
    }

    // ✅ 4. Sửa danh mục
    @GetMapping("/edit/{id}")
    public ModelAndView edit(ModelMap model, @PathVariable("id") Long id) {
        Optional<CategoryEntity> optCategory = categoryService.findById(id);
        CategoryModel cateModel = new CategoryModel();

        if (optCategory.isPresent()) {
            CategoryEntity entity = optCategory.get();
            BeanUtils.copyProperties(entity, cateModel);
            cateModel.setIsEdit(true);
            model.addAttribute("category", cateModel);
            return new ModelAndView("views/admin/categories/addOrEdit", model);
        }

        model.addAttribute("message", "Category not found!");
        return new ModelAndView("forward:/admin/categories", model);
    }

    // ✅ 5. Xóa danh mục
    @GetMapping("/delete/{id}")
    public ModelAndView delete(ModelMap model, @PathVariable("id") Long id) {
        categoryService.deleteById(id);
        model.addAttribute("message", "Category is deleted!");
        return new ModelAndView("forward:/admin/categories/searchpaginated", model);
    }

    // ✅ 6. Tìm kiếm không phân trang
    @GetMapping("/search")
    public String search(ModelMap model,
                         @RequestParam(name = "name", required = false) String name) {

        List<CategoryEntity> list;
        if (StringUtils.hasText(name)) {
            list = categoryService.findByNameContaining(name);
        } else {
            list = categoryService.findAll();
        }
        model.addAttribute("categories", list);
        return "views/admin/categories/search";
    }

    // ✅ 7. Tìm kiếm có phân trang
    @GetMapping("/searchpaginated")
    public String searchPaginated(ModelMap model,
                                  @RequestParam(name = "name", required = false) String name,
                                  @RequestParam("page") Optional<Integer> page,
                                  @RequestParam("size") Optional<Integer> size) {

        int currentPage = page.orElse(1);
        int pageSize = size.orElse(3);
        Pageable pageable = PageRequest.of(currentPage - 1, pageSize, Sort.by("name"));

        Page<CategoryEntity> resultPage;

        if (StringUtils.hasText(name)) {
            resultPage = categoryService.findByNameContaining(name, pageable);
            model.addAttribute("name", name);
        } else {
            resultPage = categoryService.findAll(pageable);
        }

        int totalPages = resultPage.getTotalPages();
        if (totalPages > 0) {
            int start = Math.max(1, currentPage - 2);
            int end = Math.min(currentPage + 2, totalPages);

            if (totalPages > 5) {
                if (end == totalPages) start = end - 5;
                else if (start == 1) end = start + 5;
            }

            List<Integer> pageNumbers = IntStream.rangeClosed(start, end)
                    .boxed()
                    .collect(Collectors.toList());
            model.addAttribute("pageNumbers", pageNumbers);
        }

        model.addAttribute("categoryPage", resultPage);
        return "views/admin/categories/searchpaging";
    }

    // ✅ 8. Xem chi tiết danh mục
    @GetMapping("/view/{id}")
    public String viewCategory(@PathVariable("id") Long id, ModelMap model) {
        CategoryEntity category = categoryService.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid category Id:" + id));
        model.addAttribute("category", category);
        return "views/admin/categories/view"; // ✅ trỏ tới view.html
    }
}
