package vo;

import java.util.UUID;

public final class OrderItemDetails {

  private final UUID productId;
  private final int quantity;
  private final Money price;

  public OrderItemDetails(UUID productId,
      int quantity,
      Money price) {

    if (quantity < 1) {
      throw new IllegalArgumentException("Кількість повинна бути ≥ 1");
    }

    this.productId = productId;
    this.quantity = quantity;
    this.price = price;
  }

  public Money totalPrice() {
    return new Money(
        price.getCurrency(),
        price.getAmount() * quantity
    );
  }
}
