//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        final String COMPANY_NAME = "HDFC Life";
            // Create Employee Object
            Employee emp = new Employee("Priya Mehra", 22, "Pune", 86.7f);
            // Print Employee Profile
            emp.printEmployeeDetails(COMPANY_NAME);


            // Prime Employee Codes
            Utility.printPrimeEmployeeCodes();
            // Badge Pattern (3 levels as per sample, change parameter for more levels)
            Utility.printBadgePattern(3);
            // Compensation Calculator
            CompensationCalculator.calculateAndPrint(58000.50f);
    }
}