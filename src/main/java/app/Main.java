package app;

import aggregate.Customer;
import aggregate.Order;
import entity.Product;
import vo.*;

import java.util.UUID;

public class Main {

  public static void main(String[] args) {

    Address address = new Address(
        "Україна",
        "Ужгород",
        "Вулиця Головна 1",
        "88000"
    );
    System.out.println("Адреса: " + address.format());

    Customer customer =
        new Customer("Іван Іванов",
            "ivan@gmail.com",
            address);

    Dimensions dimensions = new Dimensions(10, 5, 2);
    System.out.println("Обʼєм товару: " + dimensions.volume());

    ProductDetails details =
        new ProductDetails("Телефон",
            "Смартфон",
            dimensions);

    Money price = new Money("USD", 500);

    Product product = new Product(details, price, 10);

    Order order = new Order(UUID.randomUUID(), address);

    order.addItem(product, 2);

    order.changeStatus(OrderStatus.CONFIRMED);
    order.changeStatus(OrderStatus.SHIPPED);

    customer.addOrder(order);

    System.out.println("Загальна вартість замовлення: "
        + order.getTotalPrice().format());

    System.out.println("Статус замовлення: "
        + order.getStatus());

    System.out.println("Чи має клієнт активні замовлення: "
        + customer.hasActiveOrders());

    System.out.println("Програму виконано успішно.");
  }
}
