package com.akhilesh.basic.app;

import java.util.Iterator;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.akhilesh.basic.entity.Address;
import com.akhilesh.basic.entity.Employee;

public class TestApp4 {
	@SuppressWarnings("unchecked")
	public static void main(String[] args) {
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("akhilesh");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		String jpql="from Employee e";
		Query q=entityManager.createQuery(jpql);
		List<Employee> list=q.getResultList();
		if(!list.isEmpty()) {
			Iterator<Employee> itr=list.iterator();
			while(itr.hasNext()) {
				Employee employee=itr.next();
				System.out.println("No is "+ employee.getEmpNo());
	    		System.out.println("Name is "+ employee.getEmpName());
	    		System.out.println("sal is "+ employee.getEmpSal());
	    		Address address = employee.getAddress();
	    		System.out.println("House No is " + address.getHouseNo());
	    		System.out.println("House Name is " + address.getHouseName());
	    		System.out.println("Pincode is " + address.getPinCode());
	    		System.out.println("_______________________________________...");
			}
		}
		else {
			System.out.println("Object Not Found");
		}

}
}
