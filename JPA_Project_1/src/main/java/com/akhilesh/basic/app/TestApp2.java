package com.akhilesh.basic.app;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.akhilesh.basic.entity.Employee;

public class TestApp2 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Id");
		Integer empId = scanner.nextInt();
		System.out.println("Enter Name...");
		String empName= scanner.next();
		System.out.println("Enter Sal..");
		Double empSal=scanner.nextDouble();
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("akhilesh");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		Employee employee = entityManager.find(Employee.class, empId);
		entityTransaction.begin();
		employee.setEmpName(empName);
		employee.setEmpSal(empSal);
		entityTransaction.commit();
		System.out.println("Object Updated....");
	}

}
