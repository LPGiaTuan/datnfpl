package com.vn.Gearvn.controller.admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.vn.Gearvn.entity.Categories;
import com.vn.Gearvn.service.CategoryService;

import jakarta.websocket.server.PathParam;

@Controller
@RequestMapping("/gearvn/admin/categories")
public class CategoryAdminController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping("/")
    public String home(Model model) {
        try {
            model.addAttribute("category", new Categories());

            List<Categories> categories = categoryService.findAll();
            model.addAttribute("categories", categories);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        return "category/admin";
    }

    @PostMapping("/save")
    public String save(Model model, @RequestParam("name") String name, @ModelAttribute Categories categories, RedirectAttributes redirectAttributes) {
        try {
            categoryService.save(categories);
            redirectAttributes.addFlashAttribute("success", "Thêm Danh Mục Thành Công!");

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("success", "Thêm Sản Phẩm Thất Bại!");
            System.out.println(e.getMessage());
        }

        return "redirect:/gearvn/admin/products/";
    }

    @PostMapping("/delete/{name}")
    public String delete(@PathParam("name") String name, RedirectAttributes redirectAttributes) {
        try {
            categoryService.deleteByName(name);
            redirectAttributes.addFlashAttribute("success", "Xóa Danh Mục Thành Công!");

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("success", "Xóa Sản Phẩm Thất Bại!");
            System.out.println(e.getMessage());
        }

        return "redirect:/gearvn/admin/categories/";
    }

    @GetMapping("/view/{name}")
    public String view(@PathVariable("name") String name, Model model) {
        try {
            Categories category = categoryService.findByName(name);
            model.addAttribute("category", category);

            List<Categories> categories = categoryService.findAll();
            model.addAttribute("categories", categories);

        } catch(Exception ex) {
            System.out.println(ex.getMessage());
        }

        return "category/admin";
    }
}
