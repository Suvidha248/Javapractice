package collectionspractive;

import java.util.*;

public class Employee {
	
	String name;
	int Id;
	double salary;
	String country;
	
	

	public Employee(String name, int id, double salary, String country) {
		super();
		this.name = name;
		Id = id;
		this.salary = salary;
		this.country = country;
	}
	
	@Override
	public String toString() {
		return "Employee [name=" + name + ", Id=" + Id + ", salary=" + salary + ", country=" + country + "]";
	}


	public static void main(String[] args) {

		Employee e1=new Employee("Modi",101,55555.55,"India");
		Employee e2=new Employee("Bieden",102,66666.66,"USA");
		Employee e3=new Employee("Rahul",103,22222.21,"India");
		Employee e4=new Employee("John",104,11111.11,"USA");
		
		List<Employee> emp=new ArrayList<>(Arrays.asList(e1,e2,e3,e4));
		for (Employee employee : emp) {
			System.out.println(employee);
		}
		
//		calculate sum of salary of same country
		List<Employee> counted = new ArrayList<>();

		for (int i = 0; i < emp.size(); i++) {

		    Employee current = emp.get(i);

		    if (counted.contains(current.country)) {
		        continue;
		    }

		    double sum = 0;

		    // inner enhanced for
		    for (Employee e : emp) {
		        if (e.country.equals(current.country)) {
		            sum += e.salary;
		        }
		    }
		    System.out.println(current.country + " -> " + sum);
		}

// 		print names group by country
		List<String> processed = new ArrayList<>();

		for (Employee outer : emp) {

		    if (processed.contains(outer.country)) {
		        continue;
		    }

		    System.out.println(outer.country + " -> ");

		    for (Employee inner : emp) {
		        if (outer.country.equals(inner.country)) {
		            System.out.println(inner.name);
		        }
		    }

		    System.out.println();
		    processed.add(outer.country);
		}


	}
}
