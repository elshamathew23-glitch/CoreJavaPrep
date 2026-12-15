package EmployeeTask;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeMain {
    public static void main(String[] args){
        List<Employee> employeeList = Arrays.asList(
                new Employee(1,"Anu","CSE","Senior",2000),
                new Employee(2,"Manu","EC","Senior",2500),
                new Employee(3,"Renu","CSE","Senior",5000),
                new Employee(4,"Sanu","CSE","Junior",8000),
                new Employee(5, "Sanju", "EI","Junior", 4000),
                new Employee(9, "sanusha", "EI","Junior", 9000),
                new Employee(10, "Manju", "EI", "Junior",4000));

        Map<String,List<String>> answer = employeeList.stream()
                                                    .collect(Collectors.groupingBy(emp -> emp.getDepartment(),Collectors.mapping(s -> s.getName(),Collectors.toList())));

        System.out.println( "department-name :" +answer);
        Map<Double,Set<String>> out= employeeList.stream()
                .collect(Collectors.groupingBy(emp -> emp.getSalary(),Collectors.mapping(c->c.getName(),Collectors.toCollection(()->new TreeSet<>()))));
        out.forEach((sal,name)-> System.out.println());


        Map<String, Optional<Employee>> output = employeeList.stream()
                                                .collect(Collectors.groupingBy(Employee::getDepartment,Collectors.maxBy(Comparator.comparing(Employee::getSalary))));

       output.forEach((name,sal)-> sal.ifPresent(emp->System.out.println("Department : " + name + " Salary :" + emp.getSalary())));

        // COUNT EMPLOYEES IN EACH DEPARTMENT
        Map<String, Long> count = employeeList.stream().collect(Collectors.groupingBy(emp -> emp.getDepartment(), Collectors.counting()));
        for (Map.Entry<String, Long> entry : count.entrySet()) {
           // System.out.println("Department  : " + entry.getKey() + "  Count  : " + entry.getValue());
        }

        //GROUP EMPLOYEES BY DEPARTMENT
        //highest salary by Department wise

        Map<String, Optional<Employee>> res = employeeList.stream().collect(Collectors.groupingBy(emp->emp.getDepartment(),Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
        for (Map.Entry<String, Optional<Employee>> entry : res.entrySet()) {
            //System.out.println("Department  : " + entry.getKey() + "  Count  : " + entry.getValue());
        }
        //Group department with names as set

        Map<String, Set<String>> result = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.mapping(Employee::getName,Collectors.toSet())));
        for (Map.Entry<String, Set<String>> entry : result.entrySet()) {
            //System.out.println("Department  : " + entry.getKey() + "  List of names  : " + entry.getValue());
        }
        //OUTPUT:
        //Department  : EI  List of names  : [sanusha, Sanju, Manju]
        //Department  : CSE  List of names  : [Sanu, Anu, Renu]
        //Department  : EC  List of names  : [Manu]

        //Group employees by department and subgroup by experience

        Map<String,Map<String,List<String>>> list = employeeList.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.groupingBy(Employee::getExperience,Collectors.mapping(Employee::getName,Collectors.toList()))));
        for (Map.Entry<String,Map<String,List<String>>> entry : list.entrySet()) {
            System.out.println("Department  : " + entry.getKey() + "  Experience : " + entry.getValue());
        }
        //OUTPUT
        //Department  : EI  Experience : {Junior=[Sanju, sanusha, Manju]}
        //Department  : CSE  Experience : {Junior=[Sanu], Senior=[Anu, Renu]}
        //Department  : EC  Experience : {Senior=[Manu]}

    }
}
