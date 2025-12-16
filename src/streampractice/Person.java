package streampractice;

import java.time.LocalDate;
import java.time.Period;
import java.util.*;
import java.util.stream.Collectors;

public class Person {
//	We have a list collection named Roster containing Person objects, Both are defined below.. Using these, solve
//	question number 1 and 2.

	public enum Sex {
	MALE, FEMALE
	}
	String name;
	LocalDate birthday;
	Sex gender;
	String emailAddress;
	// ...
	public Sex getGender() {
		return gender;
	}
	public int getAge() {
		return Period.between(birthday, LocalDate.now()).getYears();
	}
	public String getName() {
		return name;
	}
	
	public Person(String name, LocalDate birthday, Sex gender, String emailAddress) {
		super();
		this.name = name;
		this.birthday = birthday;
		this.gender = gender;
		this.emailAddress = emailAddress;
	}
	public static void main(String[] args) {
		
		List<Person> roster = new ArrayList<>();
		
		roster.add(new Person("John", LocalDate.of(1990, 5, 10), Person.Sex.MALE, "john@email.com"));
        roster.add(new Person("Alice", LocalDate.of(1995, 3, 15), Person.Sex.FEMALE, "alice@email.com"));
        roster.add(new Person("Mark", LocalDate.of(1988, 8, 20), Person.Sex.MALE, "mark@email.com"));
        
     // Question One: Calculate the average age of all male members contained in the collection roster using a
    //  Java streams pipeline that consists of the aggregate operations and assign the result to average.
        
//        roster.stream()
//    	  .filter(p->p.getGender()==Person.Sex.MALE)
//    	  .mapToInt(Person::getAge)
//    	  .forEach(System.out::println);
    	 
  	  
        
        double ave = roster.stream()
        	  .filter(p->p.getGender()==Person.Sex.MALE)
        	  .mapToInt(Person::getAge)
        	  .average()
        	  .orElse(0.0);
        System.out.println(ave);

//        Question two: Please process the persons contained in the roster collection, extract the male names, and store
//        them in a list of strings (defined below ) named, namesofMaleememberscollect , Use Java Streams,
//        Aggregate Operations and Lambda Expressions.
//        List<string> namesofMaleMembers
        
        List<String> namesofMaleMembers=roster.stream()
          	    .filter(p->p.getGender()==Person.Sex.MALE)
          	    .map(Person::getName)
          	    .collect(Collectors.toList());
          	    
        System.out.println(namesofMaleMembers);
	}

}
