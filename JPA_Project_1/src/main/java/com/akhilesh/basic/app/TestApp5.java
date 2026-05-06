package com.akhilesh.basic.app;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.akhilesh.basic.entity.Employee;

public class TestApp5 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter Name");
		String empName = scanner.next();
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("akhilesh");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction=entityManager.getTransaction();
		entityTransaction.begin();
		String jpql="DELETE FROM Employee e WHERE e.empName=:Name";
		Query query=entityManager.createQuery(jpql);
		query.setParameter("Name", empName);
	int count=	query.executeUpdate();
		System.out.println(count+" : Delete Object...");
		entityTransaction.commit();
	}

}
