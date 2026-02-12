package vo;

public final class ProductDetails {

  private final String name;
  private final String description;
  private final Dimensions dimensions;

  public ProductDetails(String name,
      String description,
      Dimensions dimensions) {

    if (name == null || name.isBlank()) {
      throw new IllegalArgumentException("Назва не може бути порожньою");
    }

    this.name = name;
    this.description = description;
    this.dimensions = dimensions;
  }

  public String shortDescription() {
    return name + " - " + description;
  }
}
