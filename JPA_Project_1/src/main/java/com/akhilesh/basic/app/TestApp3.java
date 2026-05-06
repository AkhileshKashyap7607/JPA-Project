package com.akhilesh.basic.app;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.akhilesh.basic.entity.Employee;

public class TestApp3 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Id");
		Integer empId = scanner.nextInt();
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("akhilesh");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		Employee employee = entityManager.find(Employee.class, empId);
		entityTransaction.begin();
		entityManager.remove(employee);
		entityTransaction.commit();
		System.out.println("Object Deleted....");
	}

}
