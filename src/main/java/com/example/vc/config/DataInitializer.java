package com.example.vc.config;

import com.example.vc.catalog.Category;
import com.example.vc.catalog.CategoryRepository;
import com.example.vc.catalog.Flower;
import com.example.vc.catalog.FlowerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("dev")
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final FlowerRepository flowerRepository;

    public DataInitializer(CategoryRepository categoryRepository, FlowerRepository flowerRepository) {
        this.categoryRepository = categoryRepository;
        this.flowerRepository = flowerRepository;
    }

    @Override
    public void run(String... args) {
        if (flowerRepository.count() > 0) {
            return;
        }

        Category roses = categoryRepository.findByNameIgnoreCase("Roses")
                .orElseGet(() -> {
                    Category c = new Category();
                    c.setName("Roses");
                    c.setDescription("Classic roses for every occasion");
                    return categoryRepository.save(c);
                });

        Category tulips = categoryRepository.findByNameIgnoreCase("Tulips")
                .orElseGet(() -> {
                    Category c = new Category();
                    c.setName("Tulips");
                    c.setDescription("Colorful tulips, seasonal");
                    return categoryRepository.save(c);
                });

        Flower f1 = new Flower();
        f1.setName("Red Rose Premium");
        f1.setSku("ROSE-RED-001");
        f1.setColor("Red");
        f1.setStemLength(50);
        f1.setBasePrice(3.50);
        f1.setDescription("Long-stemmed red rose, premium grade.");
        f1.setImageUrl("https://images.unsplash.com/photo-1442410519123-a33d5dc262b1?w=800&q=80");
        f1.setCategory(roses);

        Flower f2 = new Flower();
        f2.setName("White Rose Classic");
        f2.setSku("ROSE-WHT-002");
        f2.setColor("White");
        f2.setStemLength(45);
        f2.setBasePrice(3.20);
        f2.setDescription("Elegant white rose for weddings and anniversaries.");
        f2.setImageUrl("https://images.unsplash.com/photo-1524592094714-0f0654e20314?w=800&q=80");
        f2.setCategory(roses);

        Flower f3 = new Flower();
        f3.setName("Yellow Tulip Spring");
        f3.setSku("TULIP-YLW-010");
        f3.setColor("Yellow");
        f3.setStemLength(30);
        f3.setBasePrice(2.10);
        f3.setDescription("Bright yellow tulip, perfect for spring bouquets.");
        f3.setImageUrl("https://images.unsplash.com/photo-1457089328109-e5d9bd499191?w=800&q=80");
        f3.setCategory(tulips);

        flowerRepository.saveAll(List.of(f1, f2, f3));
    }
}
