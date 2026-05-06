package com.akhilesh.basic.app;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.akhilesh.basic.entity.Employee;

public class TestApp {

	@SuppressWarnings("unused")
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Id");
		Integer empId = scanner.nextInt();
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("akhilesh");
		EntityManager entityManager = entityManagerFactory.createEntityManager();

		Employee employee = entityManager.find(Employee.class, empId);
		if (employee != null) {
			System.out.println("Id is : " + employee.getEmpId() + "\nName is : " + employee.getEmpName() + "\nSal is : "
					+ employee.getEmpSal());

		}

		else {
			System.out.println("No object....");
		}
	}

}
