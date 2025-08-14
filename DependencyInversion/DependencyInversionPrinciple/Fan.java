package DependencyInversion.DependencyInversionPrinciple;

public class Fan implements Switchable{
    @Override
    public void turnOn() {
        System.out.println("Fan on!");
    }

    @Override
    public void turnOff() {
        System.out.println("Fan off!");
    }
}
