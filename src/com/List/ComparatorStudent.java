package com.List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student {
	private String sname;
	private int no;
	private int marks;
	public Student(String sname, int no, int marks) {
		super();
		this.sname = sname;
		this.no = no;
		this.marks = marks;
	}
	@Override
	public String toString() {
		return "Student [sname=" + sname + 
				", no=" + no +
				", marks=" + marks + "]";
	}
	
	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public int getNo() {
		return no;
	}

	public void setNo(int no) {
		this.no = no;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}
	
}
public class ComparatorStudent {

	public static void main(String[] args) {
		Student std1=new Student("abhi",3,100);
		Student std2=new Student("sasi",1,86);
		Student std3=new Student("abhi",6,89);
		Student std4=new Student("abhi",4,94);
		Student std5=new Student("abhi",5,98);
		Student std6=new Student("abhi",2,90);
		List<Student> list=new ArrayList<>();
		list.add(std1);
		list.add(std2);
		list.add(std3);
		list.add(std4);
		list.add(std5);
		list.add(std6);
		//comparator which will not support the POJO class.
		Comparator<Student> c=new Comparator<Student>()
		{

			@Override
			public int compare(Student o1, Student o2) {
				if(o1.getNo()<o2.getNo()) {
					return 1;
				}
				else if(o1.getNo()>o2.getNo()) {
					return -1;
				}
				else {
					return 0;
				}
			}
			
			
		};
		Collections.sort(list,c);
		for(Student s:list) {
			System.out.println(s);
		}
		

	}

}
