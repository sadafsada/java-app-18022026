package com.codegnan.javaapp18022026.program;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

import com.codegnan.javaapp18022026.entity.Employee;

public class MainProgram {
	public static void main(String[] args) {
		Employee employee1=new Employee();
		employee1.setId(101);
		employee1.setFirstName("sadaf");
		employee1.setLastName("sada");
		Employee employee2=new Employee(102,"Shahadath","Mohammad");
		Employee employee3=new Employee(103,"Shabuddin","Mohammaad");
		Employee employee4=new Employee(104,"Haseena","Shabuddin");
		Employee employee5=new Employee(105,"Alima","Mahaboob");
//		HashSet  hashSet=new HashSet();
//		hashSet.add(employee1);
//		hashSet.add(employee2);
//		hashSet.add(employee3);
//		hashSet.add(employee4);
//		hashSet.add(employee5);
//		LinkedHashSet linkedHashSet=new LinkedHashSet();
//		linkedHashSet.add(employee1);
//		linkedHashSet.add(employee2);
//		linkedHashSet.add(employee3);
//		linkedHashSet.add(employee4);
//		linkedHashSet.add(employee5);
//		System.out.println("using linked hash set");
//		linkedHashSet.add(employee3);
//		linkedHashSet.add(employee2);
//		linkedHashSet.add(employee1);
//		linkedHashSet.add(employee5);
//		linkedHashSet.add(employee4);
//		
//		for(Object obj:linkedHashSet) {
//			Employee employee = (Employee)obj;
//			int employeeId=employee.getId();
//			String firstName=employee.getFirstName();
//			String lastName=employee.getLastName();
//			System.out.println("EmployeeId "+employeeId);
//			System.out.println("FirstName "+firstName);
//			System.out.println("LastName "+lastName);
//			System.out.println();
//			
//			
//		}
//		System.out.println("using hash set");
//		for(Object obj:hashSet) {
//			Employee employee = (Employee)obj;
//			int employeeId=employee.getId();
//			String firstName=employee.getFirstName();
//			String lastName=employee.getLastName();
//			System.out.println("EmployeeId "+employeeId);
//			System.out.println("FirstName "+firstName);
//			System.out.println("LastName "+lastName);
//			System.out.println();
//			
//			
//		}
		TreeSet treeSet=new TreeSet();
		
		treeSet.add(employee1);
		treeSet.add(employee2);
		treeSet.add(employee3);
		treeSet.add(employee4);
		treeSet.add(employee5);
		System.out.println("using tree set");
		for(Object obj:treeSet) {
			Employee employee = (Employee)obj;
			int employeeId=employee.getId();
			String firstName=employee.getFirstName();
			String lastName=employee.getLastName();
			System.out.println("EmployeeId "+employeeId);
			System.out.println("FirstName "+firstName);
			System.out.println("LastName "+lastName);
			System.out.println();
			
			
		}
		
		
	}

}
