package org.orange_hrm.other_homeworks;

import java.util.*;

public class MapHW2 {

    public static void main(String[] args) {

        Map<String, List<String>> employees = new HashMap<>();

        employees.put("QA Engineer", new ArrayList<>(
                List.of("Anna", "Marta", "John")));

        employees.put("Developer", new ArrayList<>(
                List.of("Piotr", "Tomasz")));

        employees.put("HR Manager", new ArrayList<>(
                List.of("Karolina")));


        System.out.println("\nTask 1 \n");

        //Task1a:

        System.out.println(employees.get("QA Engineer"));

        //Task1b:

        System.out.println(employees.get("Developer").get(1));

        //Task1c:

        System.out.println(positionExists(employees, "Business Analyst"));

        //Task1d:

        employees.get("QA Engineer").add("Kamil");
        System.out.println(employees.get("QA Engineer"));

        //Task1e:

        System.out.println(employees.keySet());


        System.out.println("\nTask 2 \n");

        //Task2a:

        List<String> positionsWithMoreThanOneEmployee = employees.entrySet().stream()
                .filter(entry -> entry.getValue().size() > 1)
                .map(entry -> entry.getKey())
                .toList();

        System.out.println(positionsWithMoreThanOneEmployee);

        //Task2b:

        long numOfEmployees = employees.entrySet().stream()
                .flatMap(entry -> entry.getValue().stream())
                .count();

        System.out.println(numOfEmployees);

        //Task2c:

        System.out.println(employees.values().stream()
                .flatMap(list -> list.stream())
                .toList());

        //Task3

        System.out.println("\nTask 3 \n");

        List<String> employeesWithPresentations = new ArrayList<>();

        employeesWithPresentations.add("Anna");
        employeesWithPresentations.add("Marta");
        employeesWithPresentations.add("Piotr");
        employeesWithPresentations.add("John");
        employeesWithPresentations.add("Karolina");
        employeesWithPresentations.add("Tomasz");

        System.out.println(employeesWithPresentations.get(2));

        employeesWithPresentations.add(1, "Julia");

        employeesWithPresentations.remove("John");

        System.out.println(employeesWithPresentations);

        //Task4_ver1:

        System.out.println("\nTask 4_ver1 \n");

        Map<String, List<String>> employeesHR = new HashMap<>();

        employeesHR.put("QA Engineer", new ArrayList<>(
                List.of("Anna", "Marta", "John")));

        employeesHR.put("Developer", new ArrayList<>(
                List.of("Piotr", "Tomasz")));

        employeesHR.put("HR Manager", new ArrayList<>(
                List.of("Karolina")));

        //4a:

        System.out.println(findPosition(employeesHR, "Marta"));

        //4b:

        changePositionForEmployee(employeesHR, "Developer", "John");

        //4c:

        System.out.println(isActiveEmployee(employeesHR, "Adam"));

        //4d:

        System.out.println(getEmployeesNamesByPosition(employeesHR, "Developer"));

        //Task 4_ver2

        System.out.println("\nTask 4_ver2 \n");

        Map<String, String> employeesHR2 = new HashMap<>();

        employeesHR2.put("Anna", "QA Engineer");
        employeesHR2.put("Marta", "QA Engineer");
        employeesHR2.put("John", "QA Engineer");
        employeesHR2.put("Piotr", "Developer");
        employeesHR2.put("Tomasz", "Developer");
        employeesHR2.put("Karolina", "HR Manager");

        //Task 4a_ver2

        System.out.println(employeesHR2.get("Marta"));

        //Task 4b_ver2

        System.out.println("Before " + employeesHR2);

        employeesHR2.put("John", "Developer");

        System.out.println("After " + employeesHR2);

        //Task 4c_ver2

        System.out.println(employeesHR2.containsKey("Adam"));

        //Task 4d_ver2

        List<String> developers = employeesHR2.entrySet().stream()
                .filter(entry -> entry.getValue().equals("Developer"))
                .map(entry -> entry.getKey())
                .toList();

        System.out.println(developers);
    }

    public static boolean positionExists(Map<String, List<String>> employees, String searchedPosition) {

        return employees.keySet().stream().anyMatch(p -> p.equals(searchedPosition));
    }

    public static String findPosition(Map<String, List<String>> employees, String name) {

        return employees.entrySet().stream()
                .filter(entry -> entry.getValue().contains(name))
                .map(entry -> entry.getKey())
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No such employee"));
    }

    public static void changePositionForEmployee(Map<String, List<String>> employees, String newPosition, String employeeName) {

        String oldPositionForEmployee = findPosition(employees, employeeName);

        employees.get(oldPositionForEmployee).remove(employeeName);
        employees.get(newPosition).add(employeeName);
    }

    public static boolean isActiveEmployee(Map<String, List<String>> employees, String employeeName) {

        return employees.values().stream()
                .anyMatch(entry -> entry.contains(employeeName));
    }

    public static List<String> getEmployeesNamesByPosition(Map<String, List<String>> employees, String position) {

        return employees.entrySet().stream()
                .filter(entry -> entry.getKey().equals(position))
                .map(entry -> entry.getValue())
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No such position"));
    }
}