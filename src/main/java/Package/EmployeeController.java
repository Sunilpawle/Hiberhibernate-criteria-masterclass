package Package;

import java.util.List;


public class EmployeeController {

    private EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    
    public void addEmployee(String name, String role, double salary) {
        System.out.println("\n--- Add Employee ---");
        String result = service.saveEmployee(name, role, salary);
        System.out.println(result);
    }

    
    public void showAllEmployees() {
        System.out.println("\n--- All Employees ---");
        List<Employee> list = service.getAllEmployees();
        if (list.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }
        for (Employee e : list) {
            System.out.println(e);
        }
    }

    
    public void showEmployeeById(int id) {
        System.out.println("\n--- Employee by ID: " + id + " ---");
        Employee emp = service.getEmployeeById(id);
        if (emp != null) System.out.println(emp);
    }

    
    public void showByRole(String role) {
        System.out.println("\n--- Employees with Role: " + role + " ---");
        List<Employee> list = service.getEmployeesByRole(role);
        for (Employee e : list) {
            System.out.println(e.getName() + " | " + e.getRole() 
                             + " | " + e.getSalary());
        }
    }

    
    public void searchByName(String pattern) {
        System.out.println("\n--- Search: " + pattern + " ---");
        List<Employee> list = service.searchByName(pattern);
        for (Employee e : list) {
            System.out.println(e.getName() + " | " + e.getRole());
        }
    }

    
    public void showBySalaryRange(double min, double max) {
        System.out.println("\n--- Salary Range: " + min + " - " + max + " ---");
        List<Employee> list = service.getEmployeesBySalaryRange(min, max);
        for (Employee e : list) {
            System.out.println(e.getName() + " → ₹" + e.getSalary());
        }
    }

   
    public void showSortedBySalaryAsc() {
        System.out.println("\n--- Sorted by Salary (Low → High) ---");
        List<Employee> list = service.getEmployeesSortedBySalaryAsc();
        for (Employee e : list) {
            System.out.println(e.getName() + " → ₹" + e.getSalary());
        }
    }

   
    public void showSortedBySalaryDesc() {
        System.out.println("\n--- Sorted by Salary (High → Low) ---");
        List<Employee> list = service.getEmployeesSortedBySalaryDesc();
        for (Employee e : list) {
            System.out.println(e.getName() + " → ₹" + e.getSalary());
        }
    }

   
    public void showSortedByNameLength() {
        System.out.println("\n--- Custom Sort: Name Length (Short → Long) ---");
        List<Employee> list = service.getEmployeesSortedByNameLength();
        for (Employee e : list) {
            System.out.println(e.getName() 
                + " (len=" + e.getName().length() + ")"
                + " | " + e.getRole());
        }
    }

    
    public void showNameAndRole() {
        System.out.println("\n--- Name & Role Only ---");
        List<Object[]> list = service.getNameAndRole();
        for (Object[] row : list) {
            System.out.println(row[0] + " , " + row[1]);
        }
    }

   
    public void showTotalCount() {
        System.out.println("\n--- Total Employee Count ---");
        System.out.println("Count: " + service.getTotalEmployeeCount());
    }

    
    public void showMaxSalary() {
        System.out.println("\n--- Highest Salary ---");
        System.out.println("Max Salary: ₹" + service.getHighestSalary());
    }

    
    public void updateSalary(int id, double newSalary) {
        System.out.println("\n--- Update Salary ---");
        String result = service.updateSalary(id, newSalary);
        System.out.println(result);
    }

    
    public void deleteEmployee(int id) {
        System.out.println("\n--- Delete Employee ---");
        String result = service.deleteEmployee(id);
        System.out.println(result);
    }
}