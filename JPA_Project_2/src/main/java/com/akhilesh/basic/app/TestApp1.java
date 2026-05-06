package com.akhilesh.basic.app;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.akhilesh.basic.entity.Address;
import com.akhilesh.basic.entity.Employee;


public class TestApp1 {
	@SuppressWarnings({ "resource" })
	public static void main(String[] args) {
	
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("akhilesh");
	EntityManager em = emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	Scanner scanner = new Scanner(System.in);
	System.out.println("enter the employee number");
	Integer empNo=scanner.nextInt();
	scanner.nextLine();
	System.out.println("enter the employee name");
	String empName=scanner.nextLine();
	System.out.println("enter the employee sal");
	Double empSal=scanner.nextDouble();
	scanner.nextLine();
	System.out.println("enter the employee house no");
	Integer houseNo=scanner.nextInt();
	scanner.nextLine();
	System.out.println("enter the employee House name");
	String houseName=scanner.nextLine();
	System.out.println("enter the employee pincode");
	Double pinCode=scanner.nextDouble();
	try {
		
	
	Employee employee= new Employee();
	employee.setEmpNo(empNo);
	employee.setEmpName(empName);
	employee.setEmpSal(empSal);
	
	Address address= new Address();
	
	address.setHouseNo(houseNo);
	address.setHouseName(houseName);
	address.setPinCode(pinCode);
	
	employee.setAddress(address);
	
	et.begin();
	em.persist(employee);
	et.commit();
	em.close();
	emf.close();
	System.out.println("save Object");
	}
	catch(Exception e){
		e.printStackTrace();
		
	}
	
	

}
}
