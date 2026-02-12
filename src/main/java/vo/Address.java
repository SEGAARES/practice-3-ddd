package vo;

public final class Address {

  private final String country;
  private final String city;
  private final String street;
  private final String postalCode;

  public Address(String country, String city,
      String street, String postalCode) {

    if (country == null || city == null ||
        street == null || postalCode == null) {
      throw new IllegalArgumentException("Некоректна адреса");
    }

    this.country = country;
    this.city = city;
    this.street = street;
    this.postalCode = postalCode;
  }

  public String format() {
    return country + ", " + city + ", "
        + street + ", " + postalCode;
  }
}
