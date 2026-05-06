package com.akhilesh.basic.app;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import com.akhilesh.basic.entity.Address;
import com.akhilesh.basic.entity.Employee;

public class App 
{
    @SuppressWarnings({ "resource" })
	public static void main( String[] args )
    {
    	EntityManagerFactory emf=Persistence.createEntityManagerFactory("akhilesh");
    	EntityManager em = emf.createEntityManager();
    
    	Scanner scanner = new Scanner(System.in);
    	System.out.println("enter the employee number");
    	Integer empNo=scanner.nextInt();
    	Employee employee= em.find(Employee.class,empNo);
    	if(employee!=null) {
    		System.out.println("No is "+ employee.getEmpNo());
    		System.out.println("Name is "+ employee.getEmpName());
    		System.out.println("sal is "+ employee.getEmpSal());
    		Address address = employee.getAddress();
    		System.out.println("House No is " + address.getHouseNo());
    		System.out.println("House Name is " + address.getHouseName());
    		System.out.println("Pincode is " + address.getPinCode());
    		
    	}
    	else {
    		System.out.println("Object not found");
    	}
    	
    }
}
