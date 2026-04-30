package com.vn.Gearvn.controller.admin;

import java.io.File;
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
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.vn.Gearvn.entity.Categories;
import com.vn.Gearvn.entity.Products;
import com.vn.Gearvn.service.CategoryService;
import com.vn.Gearvn.service.ProductService;
import com.vn.Gearvn.service.UploadService;

@Controller
@RequestMapping("/gearvn/admin/products")
public class ProductAdminController {
	@Autowired
	private ProductService productService;
	
	@Autowired
	private CategoryService categoryService;
	
	 @Autowired
	 private UploadService uploadService;
	
	@GetMapping("/")
	public String home(Model model) {
		try {
			List<Products> products = productService.findAll();
	        model.addAttribute("products", products);
	        model.addAttribute("product", new Products());
	        
	        List<Categories> categories = categoryService.findAll();
	        model.addAttribute("categories", categories);
	        
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
		return "product/admin";
	}
	
	@PostMapping("/save")
	public String save(
	        Model model,
	        @ModelAttribute("product") Products product,
	        @RequestParam("category") String categoryName,
	        @RequestParam(value = "status", required = false) Boolean status,
	        @RequestParam("photo_file") MultipartFile photo,
	        RedirectAttributes redirectAttributes
	) {
	    try {
	        boolean productExists = productService.existsByName(product.getName());

	        if (productExists) {
	            redirectAttributes.addFlashAttribute("fail", "Sản Phẩm Đã Tồn Tại!");
	            return "redirect:/gearvn/admin/products";
	        }

	        Categories category = categoryService.findByName(categoryName);
	        
	        if (category == null) {
	            redirectAttributes.addFlashAttribute("fail", "Danh mục không hợp lệ!");
	            return "redirect:/gearvn/admin/products";
	        }
	        
	        product.setCategories(category);
	        product.setStatus(status != null ? status : false);

	        if (!photo.isEmpty()) {
	            File saveFile = uploadService.save(photo, "product");
	            product.setPhoto(saveFile.getName());
	        }

	        productService.save(product);
	        redirectAttributes.addFlashAttribute("success", "Thêm Sản Phẩm Thành Công!");
	        
	    } catch (Exception e) {
	        System.out.println(e.getMessage());
	        redirectAttributes.addFlashAttribute("fail", "Thêm Sản Phẩm Thất Bại!");
	    }

	    return "redirect:/gearvn/admin/products/";
	}
	
	@PostMapping ("/delete/{id}")
    public String delete(@PathVariable("id") Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Products products = productService.findById(id);
            String uploadDir = System.getProperty("user.dir") + "/upload/product/";
            File file = new File(uploadDir + products.getPhoto());

            if(file.exists() && file.isFile()) {
                if(file.delete()){
                    System.out.println(file.getAbsolutePath());
                } else {
                	System.out.println(file.getAbsolutePath());
                }
            } else {
            	System.out.println(file.getAbsolutePath());
            }

            productService.delete(id);

            redirectAttributes.addFlashAttribute("success", "Xóa Thành Công!");
            
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            redirectAttributes.addFlashAttribute("fail", "Xóa Thất Bại!");
        }

        return "redirect:/gearvn/admin/products/";
    }

    @PostMapping("/update/{id}")
    public String update(
    		@PathVariable("id") Long id,
            @ModelAttribute("product") Products product,
            @RequestParam("category") String categoryName,
            @RequestParam(value = "status", required = false) Boolean status,
            @RequestParam("photo_file") MultipartFile photo,
            RedirectAttributes redirectAttributes
    ) {
    	try {
            Categories category = categoryService.findByName(categoryName);

            if (category == null) {
                redirectAttributes.addFlashAttribute("fail", "Danh mục không hợp lệ!");
                return "redirect:/gearvn/admin/products/";
            }

            product.setCategories(category);
            product.setStatus(status != null ? status : false);

            productService.update(id, product, photo);

            redirectAttributes.addFlashAttribute("success", "Cập nhật sản phẩm thành công!");

        } catch (Exception ex) {
        	ex.printStackTrace();
            redirectAttributes.addFlashAttribute("fail", "Cập nhật sản phẩm thất bại!");
        }

        return "redirect:/gearvn/admin/products/";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable("id") Long id, Model model) {
        try {
            Products product = productService.findById(id);
            model.addAttribute("product", product);

            List<Products> products = productService.findAll();
            model.addAttribute("products", products);

            List<Categories> categories = categoryService.findAll();
            model.addAttribute("categories", categories);

        } catch(Exception ex) {
            System.out.println(ex.getMessage());
        }

        return "product/admin";
    }
    
    @GetMapping("/clear")
    public String view(Model model) {
    	return "redirect:/gearvn/admin/products/";
    }
}
