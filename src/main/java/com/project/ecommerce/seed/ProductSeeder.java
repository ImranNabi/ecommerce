package com.project.ecommerce.seed;

import com.project.ecommerce.entity.Product;
import com.project.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class ProductSeeder implements CommandLineRunner {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        if(productRepository.count()==0){
            List<Product> demoProducts = List.of(
                    new Product(null, "Apple iPhone 14", 799.0, "Latest Apple smartphone with A15 Bionic chip", "Smartphone", 4.8, "Amazon", 5,List.of("/products/1.jpg")),
                    new Product(null, "Samsung Galaxy S23", 749.0, "Flagship Android phone with Snapdragon 8 Gen 2", "Smartphone", 4.6, "Flipkart", 10,List.of("/products/2.jpg")),
                    new Product(null, "OnePlus 11", 699.0, "High-performance phone with fast charging", "Smartphone", 4.5, "Amazon", 8,List.of("/products/3.jpg")),
                    new Product(null, "Sony WH-1000XM5", 399.0, "Noise-cancelling wireless headphones", "Headphones", 4.7, "Amazon", 12,List.of("/products/1.jpg")),
                    new Product(null, "Dell XPS 13", 1199.0, "Compact ultrabook with Intel i7 processor", "Laptop", 4.6, "Dell Store", 6,List.of("/products/2.jpg")),
                    new Product(null, "MacBook Air M2", 1249.0, "Lightweight laptop with Apple M2 chip", "Laptop", 4.9, "Apple Store", 4,List.of("/products/3.jpg")),
                    new Product(null, "Nike Air Max 270", 149.0, "Stylish and comfortable running shoes", "Shoes", 4.4, "Nike", 15,List.of("/products/1.jpg")),
                    new Product(null, "Adidas Ultraboost", 169.0, "High-performance running shoes", "Shoes", 4.5, "Adidas", 20,List.of("/products/2.jpg")),
                    new Product(null, "Samsung 55-inch QLED TV", 999.0, "4K Ultra HD smart television", "Television", 4.7, "Croma", 3,List.of("/products/3.jpg")),
                    new Product(null, "LG Refrigerator 260L", 549.0, "Energy-efficient double-door refrigerator", "Appliance", 4.3, "Reliance Digital", 7,List.of("/products/1.jpg")),
                    new Product(null, "Fossil Smartwatch Gen 6", 299.0, "Wear OS smartwatch with fitness tracking", "Smartwatch", 4.2, "Amazon", 9,List.of("/products/2.jpg")),
                    new Product(null, "Canon EOS 90D", 1099.0, "Professional DSLR camera with 32.5MP sensor", "Camera", 4.6, "Canon Store", 2,List.of("/products/3.jpg")),
                    new Product(null, "Logitech MX Master 3", 99.0, "Ergonomic wireless mouse", "Mouse", 4.8, "Amazon", 14,List.of("/products/1.jpg")),
                    new Product(null, "HP Envy Printer", 199.0, "All-in-one wireless color printer", "Printer", 4.1, "Flipkart", 11,List.of("/products/2.jpg")),
                    new Product(null, "JBL Flip 6", 129.0, "Portable Bluetooth speaker with deep bass", "Bluetooth Speaker", 4.5, "Amazon", 18,List.of("/products/3.jpg"))
            );

            productRepository.saveAll(demoProducts);
            System.out.println("seeded demo products");
        }
else {
            System.out.println("products already existed skiiping seed");

        }
    }
}
