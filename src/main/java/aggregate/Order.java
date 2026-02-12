package aggregate;

import entity.Product;
import vo.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Order {

  private final UUID id;
  private final UUID customerId;
  private final List<OrderItemDetails> items = new ArrayList<>();
  private Money totalPrice = new Money("USD", 0);
  private OrderStatus status = OrderStatus.NEW;
  private Address shippingAddress;

  public Order(UUID customerId,
      Address shippingAddress) {

    this.id = UUID.randomUUID();
    this.customerId = customerId;
    this.shippingAddress = shippingAddress;
  }

  public void addItem(Product product, int quantity) {

    if (status == OrderStatus.SHIPPED ||
        status == OrderStatus.DELIVERED) {
      throw new IllegalStateException("Замовлення не можна змінювати");
    }

    if (!product.isAvailable(quantity)) {
      throw new IllegalArgumentException("Товар недоступний");
    }

    product.decreaseStock(quantity);

    OrderItemDetails item =
        new OrderItemDetails(
            product.getId(),
            quantity,
            product.getPrice()
        );

    items.add(item);
    recalculateTotal();
  }

  private void recalculateTotal() {

    Money sum = new Money("USD", 0);

    for (OrderItemDetails item : items) {
      sum = sum.add(item.totalPrice());
    }

    totalPrice = sum;
  }

  public void changeStatus(OrderStatus newStatus) {

    if (status == OrderStatus.NEW &&
        newStatus == OrderStatus.CONFIRMED) {
      status = newStatus;
      return;
    }

    if (status == OrderStatus.CONFIRMED &&
        newStatus == OrderStatus.SHIPPED) {
      status = newStatus;
      return;
    }

    if (status == OrderStatus.SHIPPED &&
        newStatus == OrderStatus.DELIVERED) {
      status = newStatus;
      return;
    }

    throw new IllegalStateException("Некоректна зміна статусу");
  }

  public Money getTotalPrice() {
    return totalPrice;
  }

  public OrderStatus getStatus() {
    return status;
  }
}
