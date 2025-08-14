package OpenClosePrinciple.Shape;

public class Square implements AreaCalculator{
    @Override
    public void printArea(int a, int b) {
        System.out.println("Area of the Square is :"+a*b);
    }
}
