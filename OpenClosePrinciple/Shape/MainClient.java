package OpenClosePrinciple.Shape;

public class MainClient {
    public static void main(String[] args) {
        Rectangle rec = new Rectangle();
        Square sq = new Square() ;

        rec.printArea(10,20);
        sq.printArea(30,30);
    }
}
