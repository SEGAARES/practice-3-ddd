package aggregate;

import vo.Address;
import vo.OrderStatus;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Customer {

  private final UUID id;
  private String name;
  private String email;
  private Address address;
  private final List<Order> orders = new ArrayList<>();

  public Customer(String name,
      String email,
      Address address) {

    this.id = UUID.randomUUID();
    this.name = name;
    this.email = email;
    this.address = address;
  }

  public void changeAddress(Address newAddress) {
    this.address = newAddress;
  }

  public void addOrder(Order order) {
    orders.add(order);
  }

  public boolean hasActiveOrders() {
    for (Order order : orders) {
      if (order.getStatus() != OrderStatus.DELIVERED) {
        return true;
      }
    }
    return false;
  }
}
