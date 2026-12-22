package com.List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Employee implements Comparable<Employee> {
	private String empName;
	private double salary;
	@Override
	public String toString() {
		return "Employee [empName=" + empName + ", salary=" + salary + "]";
	}
	public Employee(String empName, double salary) {
		this.empName = empName;
		this.salary = salary;
	}
	@Override
	public int compareTo(Employee o) {
		if(this.salary<o.salary) {
			return 1;
		}
		else if(this.salary>o.salary) {
			return -1;
		}
		else {
			return 0;
		}
		
	}
	
	
}

public class MainEmployee {

	public static void main(String[] args) {
		Employee emp1=new Employee("abhi",50000);
		Employee emp2=new Employee("sasi",10000);
		Employee emp3=new Employee("sruthi",30000);
		List<Employee> list=new ArrayList<>();
		list.add(emp1);
		list.add(emp2);
		list.add(emp3);
		
		Collections.sort(list);
		for(Employee e:list) {
			System.out.println(e);
		}

	}

}
