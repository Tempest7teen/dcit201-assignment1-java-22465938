// Name: Alvin Dziedzorm Avevor
// Student ID: 22465938
// Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
                new Employee("Ama Mensah", "S001", 4500),
                new HourlyEmployee("Kwame Owusu", "S002", 25, 180),
                new CommissionEmployee("Efua Asante", "S003", 2000, 30000, 0.05),
                new Intern("Yaw Boateng", "S004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.printf("Bonus for %s (10%%): GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0]));
        System.out.printf("Bonus for %s (15%%): GHS %.2f%n", staff[0].getName(), Payroll.calculateBonus(staff[0], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}