// Name: Nuvor Lilian Makafui
// Student ID: 22443498
// Question 3: Polymorphism

public class PayrollTest {
public static void main(String[] args) {
Employee[] staff = {
    new Employee("Ama Mensah", "EMP001", 5000),
    new HourlyEmployee("Kojo Asare", "EMP002", 30, 180),
    new CommissionEmployee("Akosua Boateng", "EMP003", 3000, 20000, 0.05),
    new Intern("Yaw Owusu", "EMP004")
};
for (Employee employee : staff) {
    System.out.println(employee);
}
System.out.println("\nTotal Payroll: GHS " + Payroll.totalPayroll(staff));
System.out.println("10% Bonus for Ama: GHS " + Payroll.calculateBonus(staff[0]));
System.out.println("15% Bonus for Kojo: GHS " + Payroll.calculateBonus(staff[1], 15));
System.out.println("\nEmployee Descriptions:");

for (Employee employee : staff) {
    System.out.println(Payroll.describe(employee));
}
}
}