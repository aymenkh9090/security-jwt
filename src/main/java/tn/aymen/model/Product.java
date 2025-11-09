package tn.aymen.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotNull(message = "Name of Products is required")
    @Column(nullable = false)
    private String name;
    @NotNull(message = "Price of Products is required")
    @Column(nullable = false)
    private BigDecimal price;

    public Product(BigDecimal price, String name) {
        this.price = price;
        this.name = name;
    }
}
