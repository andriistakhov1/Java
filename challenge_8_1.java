import java.time.LocalDate;
import java.time.Period;

class Worker {
    private String name;
    private LocalDate birthDate;
    private LocalDate endDate;

    public Worker(String name, String birthDateString) {
        this.name = name;
        this.birthDate = LocalDate.parse(birthDateString);
    }

    public int getAge() {
        if (birthDate == null) {
            return 0;
        }
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    public double collectPay() {
        return 0.0;
    }

    public void terminate(String endDateString) {
        this.endDate = LocalDate.parse(endDateString);
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Worker{" +
                "name='" + name + '\'' +
                ", birthDate=" + birthDate +
                ", endDate=" + endDate +
                '}';
    }
}

class Employee extends Worker {
    private long employeeId;
    private LocalDate hireDate;

    public Employee(String name, String birthDateString, long employeeId, String hireDateString) {
        super(name, birthDateString);
        this.employeeId = employeeId;
        this.hireDate = LocalDate.parse(hireDateString);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", hireDate=" + hireDate +
                "} " + super.toString();
    }
}

class SalariedEmployee extends Employee {
    private double annualSalary;
    private boolean isRetired;

    public SalariedEmployee(String name, String birthDateString, long employeeId, String hireDateString, double annualSalary) {
        super(name, birthDateString, employeeId, hireDateString);
        this.annualSalary = annualSalary;
        this.isRetired = false;
    }

    @Override
    public double collectPay() {
        double monthlyPay = annualSalary / 12;
        if (isRetired) {
            return monthlyPay * 0.8;
        }
        return monthlyPay;
    }

    public void retire() {
        this.isRetired = true;
        System.out.println(getName() + " has retired.");
    }
}

class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String birthDateString, long employeeId, String hireDateString, double hourlyRate, double hoursWorked) {
        super(name, birthDateString, employeeId, hireDateString);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double collectPay() {
        return hourlyRate * hoursWorked;
    }

    public double getDoublePay() {
        if (hoursWorked > 40) {
            return (hoursWorked - 40) * hourlyRate * 2;
        }
        return 0.0;
    }
}

public class challenge_8_1 {
    public static void main(String[] args) {
        SalariedEmployee liisi = new SalariedEmployee("Liisi Kask", "1980-05-15", 1001, "2005-01-01", 60000.0);
        System.out.println("--- Liisi (SalariedEmployee) ---");
        System.out.println("Liisi's Age: " + liisi.getAge());
        System.out.println("Liisi's Pay (before retirement): " + String.format("%.2f", liisi.collectPay()));
        liisi.retire();
        System.out.println("Liisi's Pay (after retirement): " + String.format("%.2f", liisi.collectPay()));
        System.out.println("Liisi's toString(): " + liisi.toString());

        System.out.println("\n--- Priit (HourlyEmployee) ---");
        HourlyEmployee priit = new HourlyEmployee("Priit Tamm", "1992-11-20", 2002, "2018-03-10", 25.0, 45.0);
        System.out.println("Priit's Age: " + priit.getAge());
        System.out.println("Priit's Pay: " + String.format("%.2f", priit.collectPay()));
        System.out.println("Priit's Double Pay (overtime): " + String.format("%.2f", priit.getDoublePay()));
        System.out.println("Priit's toString(): " + priit.toString());

        System.out.println("\n--- Mari (HourlyEmployee - no overtime) ---");
        HourlyEmployee mari = new HourlyEmployee("Mari Maasikas", "1995-01-01", 2003, "2020-06-01", 20.0, 35.0);
        System.out.println("Mari's Pay: " + String.format("%.2f", mari.collectPay()));
        System.out.println("Mari's Double Pay (overtime): " + String.format("%.2f", mari.getDoublePay()));
    }
}