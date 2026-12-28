// Name: Nuvor Lilian Makafui
// Student ID: 22443498
// Question 3: Polymorphism

public class Payroll {
 public static double totalPayroll(Employee[] staff) {
    double total = 0;

    for (Employee employee : staff) {
        total += employee.calculatePay();
    }

    return total;
}
public static double calculateBonus(Employee e) {
    return e.calculatePay() * 0.10;
}
public static double calculateBonus(Employee e, double percent) {
    return e.calculatePay() * (percent / 100);
}
public static String describe(Employee e) {
    if (e instanceof HourlyEmployee h) {
        return "Hours worked: " + h.getHoursWorked();
    } else if (e instanceof CommissionEmployee c) {
        return "Sales total: GHS " + c.getSalesTotal();
    } else {
        return "Fixed monthly pay: GHS " + e.calculatePay();
    }
}
}   