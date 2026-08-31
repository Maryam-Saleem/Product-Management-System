package com.example.demo.controller.uicontrollers;


import com.example.demo.dto.ProductDto;
import com.example.demo.dao.entity.ProductEntity;
import com.example.demo.dto.UpdateProductDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/ui/product")
public class ProductUIController {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper;
    private final String BACKEND_BASE_URL = "http://localhost:8080/product";

    public ProductUIController(RestTemplate restTemplate, ObjectMapper objectMapper) {
        this.restTemplate = restTemplate;
        this.objectMapper = objectMapper;
    }

    //1. Home page:
    @GetMapping("/home")
    public String homePage() {
        return "home";
    }

    // 2. Customer view: View All Products
    @GetMapping("/all")
    public String viewAllProducts(Model model) {
        try {
            ResponseEntity<List<ProductDto>> response = restTemplate.exchange(
                    BACKEND_BASE_URL + "/all-products",
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<ProductDto>>() {}
            );
            model.addAttribute("products", response.getBody());
        } catch (HttpStatusCodeException ex) {
            model.addAttribute("errorMessage", "Could not fetch products: " + ex.getResponseBodyAsString());
        }
        return "all-products-catalog";
    }

    // 3. Admin View: Dashboard with management actions
    @GetMapping("/admin")
    public String adminDashboard(Model model) {
        try {
            ResponseEntity<List<ProductDto>> response = restTemplate.exchange(
                    BACKEND_BASE_URL + "/all-products",
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<ProductDto>>() {}
            );
            model.addAttribute("products", response.getBody());
        } catch (HttpStatusCodeException ex) {
            model.addAttribute("errorMessage", "Error loading admin view: " + ex.getResponseBodyAsString());
        }
        return "admin-dashboard";
    }

    // 4. Admin Search By ID
    @GetMapping("/admin/search")
    public String adminSearchProduct(@RequestParam(required = false) Long id, Model model) {
        if (id == null) {
            return "admin-search";
        }
        try {
            ResponseEntity<ProductDto> response = restTemplate.getForEntity(BACKEND_BASE_URL + "/" + id, ProductDto.class);
            model.addAttribute("foundProduct", response.getBody());
        } catch (HttpStatusCodeException ex) {
            String cleanedMessage = extractErrorMessage(ex);
            model.addAttribute("errorMessage", cleanedMessage);
        }
        return "admin-search";
    }

    // 5. Add Product Form
    @GetMapping("/add-form")
    public String showAddForm(Model model) {
        model.addAttribute("product", new ProductDto()); // Using DTO directly instead of Entity
        return "add-product";
    }

    // 6. Handle Add Product Submit
    @PostMapping("/add")
    public String processAddProduct(@ModelAttribute("product") ProductDto productDto, Model model) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<ProductDto> request = new HttpEntity<>(productDto, headers);
            ResponseEntity<ProductDto> response = restTemplate.postForEntity(BACKEND_BASE_URL + "/add", request, ProductDto.class);

            model.addAttribute("addedProduct", response.getBody());
            model.addAttribute("successMessage", "Product added successfully!");
            model.addAttribute("product", new ProductDto()); // Reset Form
        } catch (HttpStatusCodeException ex) {
            // Intercept validation errors and parse them cleanly
            String cleanedMessage = extractErrorMessage(ex);
            model.addAttribute("errorMessage", cleanedMessage);
            model.addAttribute("product", productDto); // Retain form data
        }
        return "add-product";
    }

    // 7. Handle Delete Action
    @PostMapping("/delete/{id}")
    public String processDeleteProduct(@PathVariable Long id, Model model) {
        try {
            restTemplate.delete(BACKEND_BASE_URL + "/delete-by-id/" + id);
        } catch (HttpStatusCodeException ex) {
            model.addAttribute("errorMessage", "Failed to delete item: " + ex.getResponseBodyAsString());
        }
        return "redirect:/ui/product/admin"; // Instantly refreshes dashboard view after deletion
    }

    // 8. Edit Product Form
    @GetMapping("/edit-form/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        try {
            ResponseEntity<ProductDto> response = restTemplate.getForEntity(BACKEND_BASE_URL + "/" + id, ProductDto.class);
            model.addAttribute("product", response.getBody());
            model.addAttribute("id", id);
        } catch (HttpStatusCodeException ex) {
            model.addAttribute("errorMessage", "Product fetching failed: " + ex.getResponseBodyAsString());
        }
        return "edit-product";
    }

    // 9. Handle Edit Product Submit
    @PostMapping("/update/{id}")
    public String processUpdateProduct(@PathVariable Long id, @ModelAttribute("product") UpdateProductDto updateProductDto, Model model) {
        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<UpdateProductDto> request = new HttpEntity<>(updateProductDto, headers);
            restTemplate.put(BACKEND_BASE_URL + "/update/" + id, request);

            return "redirect:/ui/product/admin";
        } catch (HttpStatusCodeException ex) {
            String cleanedMessage = extractErrorMessage(ex);
            model.addAttribute("errorMessage", cleanedMessage);
            model.addAttribute("product", updateProductDto);
            model.addAttribute("id", id);
            return "edit-product";
        }
    }

    //end

    @GetMapping("/search")
    public String searchProduct(
            @RequestParam(required = false) Long id,
            Model model
    ) {
        if (id == null) {
            return "search-results";
        }

        String apiUrl = "http://localhost:8080/product/" + id;
        System.out.println("Calling: " + apiUrl);

        try {
            ResponseEntity<ProductDto> response =
                    restTemplate.getForEntity(apiUrl, ProductDto.class);

            model.addAttribute("foundProduct", response.getBody());

        } catch (HttpClientErrorException.NotFound ex) {
            String cleanedMessage = extractErrorMessage(ex);
            model.addAttribute("errorMessage", cleanedMessage);
        }

        return "search-results";
    }

    //get an add product form
    @GetMapping("/addAProduct")
    public String addProduct(
            Model model
    ) {
        model.addAttribute("product", new ProductEntity());
        return "add-product";
    }

    //call post function after submit button
    @PostMapping("/addAProduct")
    public String addProduct(
            @ModelAttribute("product") ProductDto productDto,
            Model model
    ) {
        String apiUrl = "http://localhost:8080/product/add";

        try {
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<ProductDto> request = new HttpEntity<>(productDto, headers);
            ResponseEntity<ProductDto> response = restTemplate.postForEntity(apiUrl, request, ProductDto.class);
            model.addAttribute("addedProduct", response.getBody());
        } catch (HttpClientErrorException.NotFound ex) {
            model.addAttribute("errorMessage", ex.getResponseBodyAsString());
        }

        return "add-product";
    }

    private String extractErrorMessage(HttpStatusCodeException ex) {
        try {
            String rawJson = ex.getResponseBodyAsString();
            Map<String, Object> errorMap = objectMapper.readValue(rawJson, Map.class);
            return errorMap.get("message").toString();
        } catch (Exception e) {
            return "An internal communication error occurred.";
        }
    }
}