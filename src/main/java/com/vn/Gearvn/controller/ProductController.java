package com.vn.Gearvn.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.vn.Gearvn.entity.Categories;
import com.vn.Gearvn.entity.Products;
import com.vn.Gearvn.service.CategoryService;
import com.vn.Gearvn.service.ProductService;

@Controller
@RequestMapping("/gearvn/products")
public class ProductController {
	@Autowired
	private ProductService productService;

	@Autowired
	private CategoryService categoryService;

	@GetMapping("/")
	public String home(Model model) {
		try {
			List<Products> products = productService.findAll();
			model.addAttribute("products", products);

			List<Categories> categories = categoryService.findAll();
			model.addAttribute("categories", categories);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		return "product/index";
	}

	@GetMapping("/category={categories}")
	public String findByCategory(@PathVariable("categories") String name, Model model) {
		try {
			List<Products> products = productService.findByCategories(name);
			model.addAttribute("products", products);

			List<Categories> categories = categoryService.findAll();
			model.addAttribute("categories", categories);

			model.addAttribute("selectedCategory", name);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		return "product/index";
	}

	@GetMapping("/search")
	public String findByName(@RequestParam("name") String name, Model model) {
		try {
			List<Products> products = productService.findByName(name.trim());

			if (products.isEmpty()) {
				model.addAttribute("message", "Sản phẩm không tồn tại");
			} else {
				model.addAttribute("products", products);
			}

			List<Categories> categories = categoryService.findAll();
			model.addAttribute("categories", categories);

			model.addAttribute("name", name);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		return "product/index";
	}

	// ✅ API hỗ trợ tìm kiếm realtime bằng JavaScript (fetch JSON)
	@GetMapping("/search/api")
	@ResponseBody
	public List<Products> searchApi(@RequestParam(value = "name", required = false) String name) {
		if (name == null || name.trim().isEmpty()) {
			return productService.findAll(); // Trả về toàn bộ sản phẩm nếu input trống
		}
		return productService.findByName(name.trim());
	}

	@GetMapping("/id={id}")
	public String findById(@PathVariable("id") Long id, Model model) {
		try {
			Products products = productService.findById(id);
			model.addAttribute("products", products);

			List<Products> relatedProducts = productService.findByCategories(products.getCategories().getName());

			Collections.shuffle(relatedProducts);

			if (relatedProducts.size() > 5) {
				relatedProducts = relatedProducts.subList(0, 5);
			}

			model.addAttribute("relatedProducts", relatedProducts);

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		return "product/detail";
	}
}
