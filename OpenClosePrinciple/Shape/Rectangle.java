package OpenClosePrinciple.Shape;

public class Rectangle implements AreaCalculator{
    @Override
    public void printArea(int a, int b) {
        System.out.println("Area of Rectangle is: "+a*b);
    }
}
