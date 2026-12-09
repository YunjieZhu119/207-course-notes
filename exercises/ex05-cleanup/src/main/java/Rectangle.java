/**
 * Represents a rectangle with a width and height.
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Creates a rectangle with the given dimensions.
     *
     * @param w the width
     * @param h the height
     */
    public Rectangle(double w,double h){
        this.width=w;
        this.height=h;
    }

    /**
     * Returns the area of this rectangle.
     *
     * @return the width multiplied by the height
     */
    public double area(){
        return width*height;
    }

    /**
     * scales both dimensions by the given factor
     * @param factor the multiplier applied to the width and height
     */
    public void scale(double factor) {
      width = width * factor;
      height = height * factor;
    }

    /**
     * Checks whether this rectangle has a greater area than another rectangle.
     *
     * @param other the rectangle to compare with
     * @return true if this rectangle has a greater area; false otherwise
     */
    public boolean isLargerThan(Rectangle other){
        return area() > other.area();
    }
}
