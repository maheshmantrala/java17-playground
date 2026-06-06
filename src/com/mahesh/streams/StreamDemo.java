package com.mahesh.streams;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamDemo {
	public static void main(String[] args) {
		
		List<Employee> emp=List.of(
				new Employee(1L, "Mahesh", "IT", 80000),
                new Employee(2L, "Ravi", "HR", 50000),
                new Employee(3L, "Kiran", "IT", 90000),
                new Employee(4L, "Suresh", "Finance", 70000));
		
		emp.stream().filter(emp1->emp1.
				salary()>70000)
		.forEach(System.out::println);
		
		emp.stream().map(Employee::name).forEach(System.out::println);
		
		emp.stream().sorted(
				(e1,e2)-> Double.compare(e1.salary(), e2.salary()))
		.forEach(System.out::println);
		
		List<String>names= emp.stream().map(Employee::name).toList();
		System.out.println(names);
		
		Map<String,List<Employee>> result=emp.stream().collect(Collectors.groupingBy(Employee::department));
		System.out.println(result);
		
		Map<String,Long> res= emp.stream().collect(Collectors.groupingBy(Employee::department,Collectors.counting()));
		System.out.println(res);
	}
}
