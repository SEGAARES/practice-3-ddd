package vo;

public final class Dimensions {

  private final double length;
  private final double width;
  private final double height;

  public Dimensions(double length,
      double width,
      double height) {

    if (length <= 0 || width <= 0 || height <= 0) {
      throw new IllegalArgumentException("Розміри повинні бути додатні");
    }

    this.length = length;
    this.width = width;
    this.height = height;
  }

  public double volume() {
    return length * width * height;
  }
}
