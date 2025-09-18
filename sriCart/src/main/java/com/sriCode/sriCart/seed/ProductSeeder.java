package com.sriCode.sriCart.seed;

import com.sriCode.sriCart.entity.Product;
import com.sriCode.sriCart.repository.ProductRepository;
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
        //If we have Empty Data into the Table we need to Insert the Data
        if (productRepository.count() == 0) {
            List<Product> demoProducts = List.of(
                    new Product(null, "Apple iPhone 15", 799.0, "Smart Phone with A16 Chip", "Phones",4.8, "Amazon", 5 ),
                    new Product(null, "Samsung Galaxy S23", 749.0, "Flagship Android with Snapdragon 8 Gen 2", "phones",4.7, "Flipkart", 8),
                    new Product(null, "Dell XPS 13", 1199.0, "Ultrabook with Intel i7 and 16GB RAM", "Laptop", 4.6, "Amazon", 3),
                    new Product(null, "Sony WH-1000XM5", 349.0, "Noise Cancelling Wireless Headphones",  "Headphones",4.9, "Croma", 10),
                    new Product(null, "Apple MacBook Air M2", 999.0, "Lightweight laptop with M2 chip", "Laptop",4.8, "Amazon", 4),
                    new Product(null, "Canon EOS R50", 679.0, "Mirrorless Camera with 24MP sensor", "Camera",4.5, "Reliance Digital", 2),
                    new Product(null, "OnePlus 11", 699.0, "Flagship killer with Snapdragon 8 Gen 2", "Smartphone",4.6, "Amazon", 6),
                    new Product(null, "JBL Flip 6", 129.0, "Portable Bluetooth Speaker", "Speaker",4.4, "Flipkart", 12),
                    new Product(null, "HP Envy x360", 899.0, "2-in-1 Laptop with Ryzen 7", "Laptop",4.7, "Amazon", 5),
                    new Product(null, "Google Pixel 7", 649.0, "Clean Android experience with Tensor chip", "Laptop",4.5, "Flipkart", 7)
            );

            productRepository.saveAll(demoProducts);
            System.out.println("Seeded Demo Products");
        }
        else {
            System.out.println("Products Already Exists Skipping");
        }
    }
}
