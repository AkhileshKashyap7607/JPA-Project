package com.akhilesh.basic.app;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.akhilesh.basic.entity.Address;
import com.akhilesh.basic.entity.Employee;

public class TestApp {
	@SuppressWarnings({ "resource" })
	public static void main( String[] args )
    {
    	EntityManagerFactory emf=Persistence.createEntityManagerFactory("akhilesh");
    	EntityManager em = emf.createEntityManager();
    	EntityTransaction et=em.getTransaction();
    
    	Scanner scanner = new Scanner(System.in);
    	System.out.println("enter the employee number");
    	Integer empNo=scanner.nextInt();
    	Employee employee= em.find(Employee.class,empNo);
    	if(employee!=null) {
    		et.begin();
    		employee.setEmpName("amit");
    		employee.setEmpSal(1100.000);
    		Address address= employee.getAddress();
    		address.setHouseName("New Home");
    		address.setPinCode(70.00);
    		et.commit();
    		System.out.println("update Object");
    		
    	}
    	else {
    		System.out.println("Object Not Found");
    	}
    	
    	}
}
