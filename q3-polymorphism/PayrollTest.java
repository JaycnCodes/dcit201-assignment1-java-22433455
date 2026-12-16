//Name: Jason Awuku Afari
// Student ID: 22433455
// Question 3: Polymorphism

public class PayrollTest{

    public static void main(String[] args){
        Employee[] staff= {
                new Employee("Ama Mensah", "S001", 4500.00),
                new HourlyEmployee("Kofi Boateng", "H001", 15.00, 180),
                new CommissionEmployee("Esi Owusu", "C001", 2000.00, 30000.00, 0.05),
                new Intern("Yaw Darko", "I001")
        };
        for (Employee e: staff){
            System.out.println(e);
        }

        System.out.println();
        System.out.println(String.format("Total payroll: GHS %.2f", Payroll.totalPayroll(staff)));
        System.out.println(String.format("Default bonus (10%%) for %s: GHS %.2f", staff[0].getName(),Payroll.calculateBonus(staff[0])));
        System.out.println(String.format("15%% bonus for %s: GHS %.2f", staff[0].getName(), Payroll.calculateBonus(staff[0],15)));

        System.out.println();
        for(Employee e: staff){
            System.out.println(Payroll.describe(e));
        }
        }
    }
