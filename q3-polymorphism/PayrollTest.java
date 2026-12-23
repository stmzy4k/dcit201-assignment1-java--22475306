//  Richmond Azuntaaba 
//  22475306
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Ama Mensah", "STF-001", 3500.0),
            new HourlyEmployee("Kwame Boateng", "STF-002", 25.0, 175.0),
            new CommissionEmployee("Akua Serwaa", "STF-003", 2000.0, 15000.0, 0.08),
            new Intern("Kofi Owusu", "STF-004")
        };

        System.out.println("===Staff Payroll ===");
        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[2];
        System.out.printf("%s 10%% Bonus: GHS %.2f%n", sample.getName(), Payroll.calculateBonus(sample));

        System.out.printf("%s 15%% Bonus: GHS %.2f%n", sample.getName(), Payroll.calculateBonus(sample, 15.0));

        System.out.println("%n=== Describe ===".replace("%n", System.lineSeparator()));
        for (Employee e : staff) {
            System.out.println( Payroll.describe(e));
        }
    }
}