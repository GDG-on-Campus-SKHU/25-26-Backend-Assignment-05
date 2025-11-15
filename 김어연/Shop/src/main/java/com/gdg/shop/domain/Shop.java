package com.gdg.shop.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Shop {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "product_name", nullable = false)
    private String productname;

    @Column(nullable = false)
    private Integer price;

    @Column(nullable = false)
    private Integer quantity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    @Builder
    public Shop(String productname, Integer price, Integer quantity, User user) {
        this.productname = productname;
        this.price = price;
        this.quantity = quantity;
        this.user = user;
    }

    public Shop update(Shop shop) {
        this.productname = shop.productname;
        this.price = shop.price;
        this.quantity = shop.quantity;
        this.user = shop.user;
        return this;
    }
}