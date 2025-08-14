package SingleResponsibility.SPrinciple;

public class Employee {
    private int sal;

    public int getSal() {
        return sal;
    }

    public void setSal(int sal) {
        this.sal = sal;
    }

    public void calculateSalary(){
        System.out.println("Your salary: Rs."+sal);
    }
}
