public class Programmer extends Employee implements Payable{

    private int workHours;
    private int hoursRate;
    private int levelBonus;

    public Programmer(String name, int workHours, int hoursRate, int levelBonus) {
        super(name);
        this.workHours = workHours;
        this.hoursRate = hoursRate;
        this.levelBonus = levelBonus;
    }

    @Override
    public void infoAboutEmployee() {
        System.out.println("Programmer: " + getName());
    }

    @Override
    public double salaryCalculation() {
        return workHours * hoursRate + levelBonus;
    }
}
