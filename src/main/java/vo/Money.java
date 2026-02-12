package vo;

import java.util.Objects;

public final class Money {

  private final String currency;
  private final double amount;

  public Money(String currency, double amount) {
    if (currency == null || currency.isBlank()) {
      throw new IllegalArgumentException("Валюта не може бути порожньою");
    }
    this.currency = currency;
    this.amount = amount;
  }

  public Money add(Money other) {
    if (!currency.equals(other.currency)) {
      throw new IllegalArgumentException("Різні валюти");
    }
    return new Money(currency, amount + other.amount);
  }

  public Money subtract(Money other) {
    if (!currency.equals(other.currency)) {
      throw new IllegalArgumentException("Різні валюти");
    }
    return new Money(currency, amount - other.amount);
  }

  public String format() {
    return currency + " " + String.format("%.2f", amount);
  }

  public String getCurrency() {
    return currency;
  }

  public double getAmount() {
    return amount;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Money money)) return false;
    return Double.compare(money.amount, amount) == 0 &&
        currency.equals(money.currency);
  }

  @Override
  public int hashCode() {
    return Objects.hash(currency, amount);
  }
}
