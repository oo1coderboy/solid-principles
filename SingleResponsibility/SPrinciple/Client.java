package SingleResponsibility.SPrinciple;

public class Client {
    public static void main(String[] args) {
        Employee e = new Employee() ;
        e.setSal(10000);

        e.calculateSalary();
        ReportGenerator rg = new ReportGenerator() ;
        rg.generateReport(e);
    }
}
