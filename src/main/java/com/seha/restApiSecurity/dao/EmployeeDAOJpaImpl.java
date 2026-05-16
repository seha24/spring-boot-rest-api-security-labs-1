package com.seha.restApiSecurity.dao;

import com.seha.restApiSecurity.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDAOJpaImpl implements EmployeeDAO{

    private EntityManager entityManager;


    //constructor injection
    @Autowired
    public EmployeeDAOJpaImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }


    @Override
    public List<Employee> findAll() {

        //create a query
        TypedQuery<Employee> query1 = entityManager.createQuery("FROM Employee", Employee.class);

        //execute and return result
        return query1.getResultList();
    }

    @Override
    public Employee findById(int id) {
        //find employee
        Employee employee1 = entityManager.find(Employee.class, id);

        //return employee
        return employee1;
    }

    @Override
    public Employee save(Employee employee) {
        //insert or update, it depends on the id (if id == 0 then insert [id equals 0 when Employee obj is constructed])
        Employee employee1 = entityManager.merge(employee);

        //return the Employee obj with the updated id from the db
        return employee1;
    }

    @Override
    public void deleteById(int id) {
        //find the employee obj to delete using id
        Employee employee1 = entityManager.find(Employee.class, id);

        //delete the employee from table
        entityManager.remove(employee1);
    }
}
