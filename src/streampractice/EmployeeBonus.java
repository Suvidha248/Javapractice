package streampractice;

import java.util.Arrays;
import java.util.List;

public class EmployeeBonus  {


	public static void main(String[] args) {
		// if salary upto 30,000, bonus->15%
//		if salary >30,000 and upto 75,000, bonus 12.5%
//		if salary >75,000, bonus 10%
//		Display names n adjusted salaries of EmployeeBonus who originally earned >50,000 and print count
		
		List<Employees> employee=Arrays.asList(new Employees("Arjun",28000),new Employees("Meera",52000),new Employees("Rahul",61000),new Employees("Divya",47000),new Employees("Karan",75000),new Employees("Neha",82000));
		List<Employees> updatedemployee=employee.stream()
				.filter(e->e.getSalary()>50000)
				.peek(e->e.setSalary(e.getSalary()*1.125))
				.toList();
		updatedemployee.forEach(System.out::println);
		System.out.println("count:"+updatedemployee.size());
	}

}

