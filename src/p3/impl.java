package p3;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class impl {
    public static void main(String [] args) {
// Find Nth Highest Sallary
        Employee employee1 = new Employee(1, "Akash", "SoftEng", 44553.0);
        Employee employee2 = new Employee(2, "akhish", "SoftEng", 44554.0);
        Employee employee3 = new Employee(3, "Suresh", "gove", 40000.0);
        Employee employee4 = new Employee(4, "mahesh", "school", 20000.0);
        Employee employee5 = new Employee(5, "Tinya", "Teacher", 60000.0);
        Employee employee6 = new Employee(6, "akhilesh", "school", 34444.0);

        List<Employee> list = Arrays.asList(employee1, employee2, employee3, employee4, employee5, employee6);
    //   System.out.println(list);
//
//        // find nth highest salary
//        List<Employee> collect = list.stream().sorted(Comparator.comparingDouble(Employee::Sallary).reversed()).collect(Collectors.toList());
//       // 2nd highest Sallary
//        System.out.println(collect.get(1));
//        //
//        System.out.println(collect.get(0));


//        Stream<Map.Entry<Double, List<Employee>>> sorted = collect.entrySet().stream()
//                .sorted(Comparator.comparingDouble(Map.Entry<Double, List<Employee>>value) -> value.getKey()).reversed());

        Map.Entry<Double, List<Employee>> nthHighest = findNthHighest(list, 2);
        System.out.println(nthHighest);

        findHighestsalayemployeeineachdepartment(list);








    }

    // A collector which perfoms the action of the downstream collector,
    // followed by an additional finishing step
    private static void findHighestsalayemployeeineachdepartment(List<Employee> list) {
        Map<String, Employee> collect = list.stream().collect(Collectors.groupingBy(Employee::department, Collectors.collectingAndThen(
                Collectors.maxBy(Comparator.comparingDouble(Employee::Sallary)), Optional::get
        )));
        System.out.println(collect);
    }

    private static Map.Entry<Double, List<Employee>>  findNthHighest(List<Employee> list , int i){
    Map<Double, List<Employee>> collect = list.stream().collect(Collectors.groupingBy(Employee::Sallary));
    List<Map.Entry<Double, List<Employee>>> collect1 = collect.entrySet().stream()
            .sorted(Comparator.comparingDouble((Map.Entry<Double, List<Employee>> value) -> value.getKey())
                    .reversed()).collect(Collectors.toList());
    return collect1.get(i);
}
}
