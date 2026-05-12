package FinalProject;

import FinalProject.enumeration.Status;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Order {

  private final LocalDateTime orderDate;

  private final User user;

  private final Address address;

  private Status status;

  private final CartItem[] cartItemArray;

  public Order(User user, Address address, CartItem[] cartItemArray, Status status) {
    this.orderDate = LocalDateTime.now();
    this.user = user;
    this.address = address;
    this.cartItemArray = cartItemArray.clone();
    this.status = status;
  }

  public LocalDateTime getOrderDate() {
    return orderDate;
  }

  public User getUser() {
    return user;
  }

  public Address getAddress() {
    return address;
  }

  public Status getStatus() {
    return status;
  }

  public CartItem[] getCartItemArray() {
    return cartItemArray.clone();
  }

  public void setStatus(Status status) {
    this.status = status;
  }

  public BigDecimal getTotalPrice() {
    BigDecimal sum = BigDecimal.ZERO;
    for (CartItem item : cartItemArray) {
      sum = sum.add(item.getSubtotal());
    }
    return sum;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("Заказ от ").append(orderDate)
        .append("\nПокупатель: ").append(user.getName())
        .append(" ").append(user.getLastName())
        .append("\nАдрес: ").append(address)
        .append("\nСтатус: ").append(status)
        .append("\nСостав:\n");
    for (CartItem item : cartItemArray) {
      sb.append("  ").append(item).append("\n");
    }
    sb.append("Итого: ").append(getTotalPrice()).append(" руб.");
    return sb.toString();
  }
}

