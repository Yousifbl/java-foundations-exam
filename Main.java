/**
 * Main — demonstrate your Employee Management System.
 *
 * YOUR TASKS:
 *   Part C — Create Manager and Intern objects, demonstrate polymorphism
 *   Part D — Add try/catch blocks for exception handling
 *
 * This file should compile and run, printing output that proves
 * all your code works correctly.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=== PART A: Salary Utilities ===");
        // TODO: Test all 4 SalaryUtils methods and print results
        // Example:
        System.out.println("Annual salary: " + SalaryUtils.calculateAnnualSalary(3000));
          System.out.println("Tax on 25000: " + SalaryUtils.calculateTax(25000));
         System.out.println("Net salary: " + SalaryUtils.calculateNetSalary(25000));
          System.out.println("After 10% raise: " + SalaryUtils.applyRaise(3000, 10));


        System.out.println("\n=== PART B: Employee Manager ===");

        // TODO: Create an EmployeeManager
        EmployeeManager mngr=new EmployeeManager();
        // TODO: Create and add at least 3 employees to it
        mngr.addEmployee(new Employee(1,"Noor","Scinece",650));
        mngr.addEmployee(new Employee(2,"Yousif","IT",550));
        mngr.addEmployee(new Employee(3,"Ameen","iT",9999));
        // TODO: Demonstrate findById (found + not found)
        System.out.println("found 1: " + mngr.findById(1));
        System.out.println("not found 7: " + mngr.findById(7));
        // TODO: Demonstrate getEmployeesByDepartment
        System.out.println("Employees in IT: " + mngr.getEmployeesByDepartment("IT"));

        System.out.println("\n=== PART C: Inheritance & Polymorphism ===");

        // TODO: Create at least 1 Manager and 1 Intern
        Manager mgr = new Manager(4, "MAha", "Scinece", 1477, 2);
        Intern intrn= new Intern(5,"Mo Salah","IT",750,"UOB");
        // TODO: Add all employees (Employee, Manager, Intern) to the manager
        mngr.addEmployee(mgr);
        mngr.addEmployee(intrn);
        // TODO: Loop through getAllEmployees() and call getBonus() on each
        //       Print: "<name> bonus: <amount>" for each one
        //       This demonstrates polymorphism — same method call, different behavior
        for (Employee employee : mngr.getAllEmployees()) {
            System.out.println(employee.getName() + " bonus: " + employee.getBonus());
        }

        System.out.println("\n=== PART D: Exception Handling ===");
        // TODO: Use try/catch to demonstrate:
        //   1. Trying to remove an employee that doesn't exist
        try {
            mngr.removeEmployee(7);
        }catch (IllegalArgumentException e) {
            System.out.println("employee that doesn't exist" + e.getMessage());
        }
        //   2. Trying to promote an employee that's already a Manager
        try {
            mngr.promoteToManager(4,10);
        }catch (IllegalArgumentException e) {
            System.out.println("employee that's already a Manager" + e.getMessage());
        }

        //   3. Trying to create an Employee with invalid data (negative salary)
        try {
            Employee empl = new Employee(6, "invalid data", "finance", -651);
        }catch (IllegalArgumentException e) {
            System.out.println("invalid data (negative salary)" + e.getMessage());
        }
        // Each try/catch should print the error message gracefully

    }
}
