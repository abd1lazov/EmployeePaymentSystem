public class Company {

    public void paySalary(Payable payable){
        double salary = payable.salaryCalculation();
        System.out.println("Salary: " + salary);
    }

    public void showEmployeeInfo(Employee employee){
        employee.infoAboutEmployee();
    }

}
