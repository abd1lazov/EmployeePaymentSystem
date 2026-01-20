public class Manager extends Employee implements Payable {

    private int baseSalary;
    private int teamSize;
    private int bonusPerEmployee;

    public Manager(String name, int baseSalary, int teamSize, int bonusPerEmployee) {
        super(name);
        this.baseSalary = baseSalary;
        this.teamSize = teamSize;
        this.bonusPerEmployee = bonusPerEmployee;
    }

    @Override
    public void infoAboutEmployee() {
        System.out.println("Manager: " + getName());
    }

    @Override
    public double salaryCalculation() {
        return baseSalary + teamSize * bonusPerEmployee;
    }
}
