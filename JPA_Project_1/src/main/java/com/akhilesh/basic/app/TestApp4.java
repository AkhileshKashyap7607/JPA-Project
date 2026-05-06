package com.akhilesh.basic.app;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.akhilesh.basic.entity.Employee;

public class TestApp4 {

	public static void main(String[] args) {
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("akhilesh");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		String jpql="SELECT e FROM Employee e";
		Query query=entityManager.createQuery(jpql);
		List<Employee> list=query.getResultList();
		for(Employee employee:list) {
			System.out.println("Id is : "+employee.getEmpId()+"\nName is : "+employee.getEmpName()+"\nSal is : "+employee.getEmpSal());
			System.out.println("👍...............................👌");
			
		}

	}

}
