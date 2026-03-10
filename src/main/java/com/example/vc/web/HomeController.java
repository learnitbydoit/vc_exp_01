package com.example.vc.web;

import com.example.vc.catalog.Flower;
import com.example.vc.catalog.FlowerRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final FlowerRepository flowerRepository;

    public HomeController(FlowerRepository flowerRepository) {
        this.flowerRepository = flowerRepository;
    }

    @GetMapping({"/", "/products"})
    public String home(@RequestParam(name = "q", required = false) String query,
                       @RequestParam(name = "page", defaultValue = "0") int page,
                       @RequestParam(name = "size", defaultValue = "12") int size,
                       Model model) {
        if (page < 0) page = 0;
        if (size <= 0 || size > 60) size = 12;
        Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "name"));

        Page<Flower> flowers = (query == null || query.isBlank())
                ? flowerRepository.findAll(pageable)
                : flowerRepository.findByNameContainingIgnoreCase(query.trim(), pageable);

        model.addAttribute("products", flowers);
        model.addAttribute("q", query == null ? "" : query);
        return "index";
    }
}
