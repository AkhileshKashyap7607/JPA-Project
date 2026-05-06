package com.akhilesh.basic.app;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.akhilesh.basic.entity.Employee;
public class App {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Employee employee = new Employee();
		System.out.println("Enter empId...");
		Integer empId = scanner.nextInt();
		System.out.println("Enter empName...");
		String empName = scanner.next();
		System.out.println("Enter empSal...");
		Double empSal = scanner.nextDouble();
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("akhilesh");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		while (true) {
			employee.setEmpId(empId);
			employee.setEmpName(empName);
			employee.setEmpSal(empSal);
			entityTransaction.begin();
			entityManager.persist(employee);
			entityTransaction.commit();
			System.out.println("Object Saved......");
			System.out.println("More operations perform press 'y' otherwise 'n'");
			char c = scanner.next().charAt(0);
			if (c == 'n') {
				System.out.println("No Operations perfrom....");
				break;

			}
			entityManager.close();
			entityManagerFactory.close();
		}
	}
}
