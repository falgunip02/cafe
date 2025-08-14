package com.cafeteria.app.model;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

public class OrderItem {
    @NotNull
    private String menuItemId;

    @NotNull
    @Positive
    private Integer quantity;

    @NotNull
    @Positive
    private Double priceAtOrder;

    public OrderItem() {}

    public OrderItem(String menuItemId, Integer quantity, Double priceAtOrder) {
        this.menuItemId = menuItemId;
        this.quantity = quantity;
        this.priceAtOrder = priceAtOrder;
    }

    // Getters and Setters
    public String getMenuItemId() {
        return menuItemId;
    }

    public void setMenuItemId(String menuItemId) {
        this.menuItemId = menuItemId;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Double getPriceAtOrder() {
        return priceAtOrder;
    }

    public void setPriceAtOrder(Double priceAtOrder) {
        this.priceAtOrder = priceAtOrder;
    }
}

