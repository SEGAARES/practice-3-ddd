package entity;

import vo.*;

import java.util.UUID;

public class Product {

  private final UUID id;
  private ProductDetails details;
  private Money price;
  private int stock;

  public Product(ProductDetails details,
      Money price,
      int stock) {

    this.id = UUID.randomUUID();
    this.details = details;
    this.price = price;
    this.stock = stock;
  }

  public boolean isAvailable(int quantity) {
    return stock >= quantity;
  }

  public void decreaseStock(int quantity) {
    if (quantity > stock) {
      throw new IllegalArgumentException("Недостатньо товару на складі");
    }
    stock -= quantity;
  }

  public void updatePrice(Money newPrice) {
    this.price = newPrice;
  }

  public UUID getId() {
    return id;
  }

  public Money getPrice() {
    return price;
  }
}
