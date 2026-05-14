package Package;

public class Main {

    public static void main(String[] args) {

        System.out.println("====== Welcome to Employee System ======");

        
        EmployeeDAO        dao        = new EmployeeDAO();
        EmployeeService    service    = new EmployeeService(dao);
        EmployeeController controller = new EmployeeController(service);

        // SAVE
        controller.addEmployee("Raj",   "Dev",    62000);
        controller.addEmployee("Nisha", "HR",     45000);
        controller.addEmployee("Omkar", "Tester", 38000);
        controller.addEmployee("Ravi",  "Tester", 80000);
        controller.addEmployee("Kiran", "Dev",    55000);
        controller.addEmployee("Om",    "Sr-QA",  72000);

        // READ
        controller.showAllEmployees();
        controller.showEmployeeById(1);
        controller.showByRole("Dev");
        controller.searchByName("R%");
        controller.showBySalaryRange(40000, 70000);

        // SORT
        controller.showSortedBySalaryAsc();
        controller.showSortedBySalaryDesc();
        controller.showSortedByNameLength();

        // PROJECTIONS & AGGREGATIONS
        controller.showNameAndRole();
        controller.showTotalCount();
        controller.showMaxSalary();

        // UPDATE & DELETE
        controller.updateSalary(1, 75000);
        controller.showEmployeeById(1);
        controller.deleteEmployee(3);
        controller.showAllEmployees();

        System.out.println("\n====== Thanks ======");
        EmployeeDAO.closeFactory(); 
    }
}