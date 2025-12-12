package streampractice;

import java.util.Arrays;
import java.util.List;

public class Employees {
	String name;
	double salary;

	public Employees(String name, double salary) {
		this.name=name;
		this.salary=salary;
	}
	

	public static void main(String[] args) {
//		Find employee names with atleast 5 characters and convert them to uppercase and arrange them alphabetically and print
		List<String> employee =Arrays.asList("John","Alexandra","Ben","David","Christina","Amy");
		employee.stream()
				.filter(s->s.length()>=5)
				.map(String::toUpperCase)
				.sorted()
				.forEach(System.out::println);

	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public double getSalary() {
		return salary;
	}


	public void setSalary(double salary) {
		this.salary = salary;
	}


	@Override
	public String toString() {
		return name + "-"+ salary;
	}

}
