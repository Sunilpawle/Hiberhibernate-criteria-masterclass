package Package;

import java.util.List;


public class EmployeeService {

    private EmployeeDAO dao;

    public EmployeeService(EmployeeDAO dao) {
        this.dao = dao;
    }

   
    public String saveEmployee(String name, String role, double salary) {
       
        if (salary <= 0) {
            return "❌ Error: Salary must be greater than 0!";
        }
        
        if (name == null || name.trim().isEmpty()) {
            return "❌ Error: Name cannot be empty!";
        }
        Employee emp = new Employee(name, role, salary);
        dao.save(emp);
        return "✅ Employee saved: " + name;
    }

    
    public List<Employee> getAllEmployees() {
        return dao.getAll();
    }

    
    public Employee getEmployeeById(int id) {
        Employee emp = dao.getById(id);
        if (emp == null) {
            System.out.println("❌ No employee found with ID: " + id);
        }
        return emp;
    }

   
    public List<Employee> getEmployeesByRole(String role) {
        List<Employee> list = dao.getByRole(role);
        if (list.isEmpty()) {
            System.out.println("❌ No employees found with role: " + role);
        }
        return list;
    }

    
    public List<Employee> searchByName(String pattern) {
        return dao.getByNamePattern(pattern);
    }

    public List<Employee> getEmployeesBySalaryRange(double min, double max) {
       
        if (min > max) {
            System.out.println("❌ Error: Min salary cannot be greater than Max!");
            return List.of();
        }
        return dao.getBySalaryRange(min, max);
    }

    
    public List<Employee> getEmployeesSortedBySalaryAsc() {
        return dao.sortBySalaryAsc();
    }

    
    public List<Employee> getEmployeesSortedBySalaryDesc() {
        return dao.sortBySalaryDesc();
    }

    
    public List<Employee> getEmployeesSortedByNameLength() {
        List<Employee> list = dao.getAll();
        list.sort((e1, e2) -> 
            e1.getName().length() - e2.getName().length()
        );
        return list;
    }

    
    public List<Object[]> getNameAndRole() {
        return dao.getNameAndRole();
    }

   
    public Long getTotalEmployeeCount() {
        return dao.getTotalCount();
    }

   
    public Double getHighestSalary() {
        return dao.getMaxSalary();
    }

    
    public String updateSalary(int id, double newSalary) {
        if (newSalary <= 0) {
            return "❌ Invalid salary!";
        }
        Employee emp = dao.getById(id);
        if (emp == null) {
            return "❌ Employee not found with ID: " + id;
        }
        emp.setSalary(newSalary);
        dao.update(emp);
        return "✅ Salary updated for: " + emp.getName();
    }

    
    public String deleteEmployee(int id) {
        Employee emp = dao.getById(id);
        if (emp == null) {
            return "❌ Employee not found with ID: " + id;
        }
        dao.delete(id);
        return "✅ Employee deleted: " + emp.getName();
    }
}