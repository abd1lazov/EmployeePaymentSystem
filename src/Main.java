public class Main {
    public static void main(String[] args) {
        Programmer programmer = new Programmer("Aku", 180,25,500);
        Manager manager = new Manager("Sam", 10000,20,5000);
        Company company = new Company();

        company.showEmployeeInfo(programmer);
        company.paySalary(programmer);

        System.out.println("-------------");

        company.showEmployeeInfo(manager);
        company.paySalary(manager);
    }
}