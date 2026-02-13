public class Rectangle {
    private double side1;
    private double side2;
    private int angleBetweenTwoSidesOfTreangle;

    public Rectangle(double side1, double side2, int angleBetweenTwoSidesOfTreangle) {
        this.side1 = side1;
        this.side2 = side2;
        this.angleBetweenTwoSidesOfTreangle = angleBetweenTwoSidesOfTreangle;
    }

    public Rectangle() {
    }

    public double getSide1() {
        return side1;
    }

    public void setSide1(double side1) {
        this.side1 = side1;
    }

    public double getSide2() {
        return side2;
    }

    public void setSide2(double side2) {
        this.side2 = side2;
    }

    public int getAngleBetweenTwoSidesOfTreangle() {
        return angleBetweenTwoSidesOfTreangle;
    }

    public void setAngleBetweenTwoSidesOfTreangle(int angleBetweenTwoSidesOfTreangle) {
        this.angleBetweenTwoSidesOfTreangle = angleBetweenTwoSidesOfTreangle;
    }

    double areaCalculator (double side1, double side2){

        return ((double) 1 / (double) 2) * side1 * side2 * Math.sin(angleBetweenTwoSidesOfTreangle);
    }

    double perimeterCalculator (double side1, double side2){
        return Math.sqrt(side1 * side1 + side2 * side2);
    }
}
