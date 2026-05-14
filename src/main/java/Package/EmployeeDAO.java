package Package;

import java.util.List;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.*;

public class EmployeeDAO {

    
    private static SessionFactory factory = new Configuration()
            .configure("hibernate.cfg.xml")
            .buildSessionFactory();

   
    public void save(Employee emp) {
        Session session = factory.openSession();
        Transaction tx  = session.beginTransaction();
        session.save(emp);
        tx.commit();
        session.close();
    }

   
    public List<Employee> getAll() {
        Session session     = factory.openSession();
        Criteria cri        = session.createCriteria(Employee.class);
        List<Employee> list = cri.list();
        session.close();
        return list;
    }

    public Employee getById(int id) {
        Session session = factory.openSession();
        Employee emp    = session.get(Employee.class, id);
        session.close();
        return emp;
    }

   
    public List<Employee> getByRole(String role) {
        Session session = factory.openSession();
        Criteria cri    = session.createCriteria(Employee.class);
        cri.add(Restrictions.eq("role", role));
        List<Employee> list = cri.list();
        session.close();
        return list;
    }

    
    public List<Employee> getByNamePattern(String pattern) {
        Session session = factory.openSession();
        Criteria cri    = session.createCriteria(Employee.class);
        cri.add(Restrictions.like("name", pattern));
        List<Employee> list = cri.list();
        session.close();
        return list;
    }

    
    public List<Employee> getBySalaryRange(double min, double max) {
        Session session = factory.openSession();
        Criteria cri    = session.createCriteria(Employee.class);
        cri.add(Restrictions.between("salary", min, max));
        List<Employee> list = cri.list();
        session.close();
        return list;
    }

    
    public List<Employee> sortBySalaryAsc() {
        Session session = factory.openSession();
        Criteria cri    = session.createCriteria(Employee.class);
        cri.addOrder(Order.asc("salary"));
        List<Employee> list = cri.list();
        session.close();
        return list;
    }

    
    public List<Employee> sortBySalaryDesc() {
        Session session = factory.openSession();
        Criteria cri    = session.createCriteria(Employee.class);
        cri.addOrder(Order.desc("salary"));
        List<Employee> list = cri.list();
        session.close();
        return list;
    }

    
    public List<Object[]> getNameAndRole() {
        Session session = factory.openSession();
        Criteria cri    = session.createCriteria(Employee.class);
        cri.setProjection(Projections.projectionList()
                .add(Projections.property("name"))
                .add(Projections.property("role"))
        );
        List<Object[]> list = cri.list();
        session.close();
        return list;
    }

    
    public Long getTotalCount() {
        Session session = factory.openSession();
        Criteria cri    = session.createCriteria(Employee.class);
        cri.setProjection(Projections.rowCount());
        Long count = (Long) cri.uniqueResult();
        session.close();
        return count;
    }

    
    public Double getMaxSalary() {
        Session session = factory.openSession();
        Criteria cri    = session.createCriteria(Employee.class);
        cri.setProjection(Projections.max("salary"));
        Double max = (Double) cri.uniqueResult();
        session.close();
        return max;
    }

    
    public void update(Employee emp) {
        Session session = factory.openSession();
        Transaction tx  = session.beginTransaction();
        session.update(emp);
        tx.commit();
        session.close();
    }

    
    public void delete(int id) {
        Session session = factory.openSession();
        Transaction tx  = session.beginTransaction();
        Employee emp    = session.get(Employee.class, id);
        if (emp != null) session.delete(emp);
        tx.commit();
        session.close();
    }

    
    public static void closeFactory() {
        factory.close();
    }
}