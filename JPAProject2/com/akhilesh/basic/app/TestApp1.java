package com.akhilesh.basic.app;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import org.apache.tomcat.jni.Address;

import com.akhilesh.basic.entity.Employee;

public class TestApp1 {
	public static void main(String[] args) {
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("akhilesh");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		Employee employee = new Employee();
		employee.setEmpNo(101);
		employee.setEmpName("sumit");
		employee.setEmpSal(12000.0);
		Address address=new Address();
	}
}
