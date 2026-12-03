package org.orange_hrm.other_homeworks;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.orange_hrm.models.Address;
import org.orange_hrm.models.TestEmployee;

import java.util.*;
import java.util.stream.Collectors;

public class TestEmployeesClass2 {

    private static final List<TestEmployee> testEmployees = List.of(
            new TestEmployee("Anna", 28, "QA Engineer", true,
                    new Address("Warszawa", "Polna")),
            new TestEmployee("Bartek", 34, "Java Developer", true,
                    new Address("Krakow", "Dluga")),
            new TestEmployee("Celina", 25, "Manual Tester", false,
                    new Address("Gdansk", "Morska")),
            new TestEmployee("Daniel", 31, "QA Engineer", true,
                    new Address(null, "Lipowa")),
            new TestEmployee("Ewa", 29, "Java Developer", false,
                    new Address("Warszawa", "Lesna")),
            new TestEmployee("Filip", 38, "QA Engineer", true,
                    new Address("Gdansk", "Krotka"))
    );

    private static final Deque<TestEmployee> testEmployeesQueue = new ArrayDeque<>();

    public static void main(String[] args) {

        System.out.println("Task 1 with the List");

        List<TestEmployee> namesOfActiveEmployees = getAgeSortedActiveEmployees(testEmployees);

        if (namesOfActiveEmployees.size() >= 2) {
            System.out.println(namesOfActiveEmployees.get(1).name());
        } else {
            System.out.println("There is no second active employee");
        }

        System.out.println("Task 1 with Optional");

        System.out.println(getSecondOldestActiveEmployeeWithOptional(testEmployees)
                .map(e -> e.name())
                .orElse("There is no second active employee"));

        System.out.println("Task 2");
        System.out.println(getCitiesOfActiveEmployees(testEmployees));

        System.out.println("Task 3");

        TestEmployee employee = findActiveEmployeeByName(testEmployees, "Adam")
                .orElseGet(() -> new TestEmployee("Adam", 55, "QA Engineer", true, new Address("Krakow", "Lipowa")));

        int adamAge = employee.age();
        System.out.println(adamAge);

        System.out.println("Task 4");

        System.out.println(findActiveEmployeeOrAnyActive(testEmployees, "Adam")
                .map(e -> e.name())
                .orElse("There are no active employees"));

        System.out.println("Task 5");
        //Zakomentowany żeby nie przerywał całego programu :)
        //System.out.println(findEmployeeByName(testEmployees, "Adam").orElseThrow(() -> new IllegalStateException("There is no employee with name = Adam")));

        System.out.println("Task 6");
        System.out.println(
                "optional.orElse(createEmployee()) ---> wykona się zawsze i stworzy nowego pracownika w pamięci, nawet gdy Optional nie jest pusty\n" +
                        "optional.orElseGet(() -> createEmployee()) ---> wykona się tylko wtedy gdy Optional jest pusty, czyli w razie potrzeby"
        );

        System.out.println("Task 7");
        System.out.println(
                "Employee employee = employees.stream()\n" +
                        "    .filter(e -> e.getAge() > 50)\n" +
                        "    .findFirst()\n" +
                        "    .get();" + " ----> kod jest niebezpieczny bo przez użycie końcowej metody get() nie jest obsłużona sytuacja gdy lista jest pusta lub gdy na liście nie ma pracownika powyżej 50 lat"
        );


        //Zwrócenie Optional<TestEmployee> i obsługa w metodzie, która to wywoła
        Optional<TestEmployee> testEmployee = testEmployees.stream()
                .filter(e -> e.age() > 50)
                .findFirst();

        //
        //testEmployee.map(e -> e.name()).orElseGet(() -> createEmployee());


        System.out.println("Task 8");
        System.out.println(findOldestActive(testEmployees));

        System.out.println("Task 9");

        addRegularEmployee(new TestEmployee("Andrzej", 20, "Developer", true, new Address("Warszawa", "Polna")));
        addRegularEmployee(new TestEmployee("Franek", 35, "QA Engineer", false, new Address("Kraków", "Czysta")));
        addRegularEmployee(new TestEmployee("Ewa", 45, "Scrum Master", true, new Address("Lublin", "Nowa")));
        addRegularEmployee(new TestEmployee("Marcin", 55, "MAnager", true, null));

        System.out.println(testEmployeesQueue);

        removeFirstEmployee();

        System.out.println(testEmployeesQueue);


    }

    public static List<TestEmployee> getAgeSortedActiveEmployees(List<TestEmployee> employees) {

        return employees.stream()
                .filter(e -> e.activity())
                .sorted(Comparator.comparingInt((TestEmployee e) -> e.age()).reversed())
                .toList();
    }

    public static Optional<TestEmployee> getSecondOldestActiveEmployeeWithOptional(List<TestEmployee> employees) {

        return employees.stream()
                .filter(e -> e.activity())
                .sorted(Comparator.comparingInt((TestEmployee e) -> e.age()).reversed())
                .skip(1)
                .findFirst();
    }

    public static Set<String> getCitiesOfActiveEmployees(List<TestEmployee> employees) {

        return employees.stream()
                .filter(e -> e.activity() && e.address() != null && e.address().city() != null)
                .map(e -> e.address().city())
                .collect(Collectors.toSet());
    }

    public static Optional<TestEmployee> findOldestActive(List<TestEmployee> employees) {

        return employees.stream()
                .filter(e -> e.activity())
                .max(Comparator.comparingInt(e -> e.age()));
    }

    public static Optional<TestEmployee> findActiveEmployeeByName(List<TestEmployee> employees, String name) {

        return employees.stream()
                .filter(e -> (e.name().equals(name) && e.activity()))
                .findFirst();
    }

    public static Optional<TestEmployee> findActiveEmployeeOrAnyActive(List<TestEmployee> employees, String name) {
        return findActiveEmployeeByName(employees, name)
                .or(() -> employees.stream()
                        .filter(e -> e.activity())
                        .findAny());
    }

    public static void addRegularEmployee(TestEmployee testEmployee) {

        testEmployeesQueue.addLast(testEmployee);
    }

    public static void addPriorityEmployee(TestEmployee testEmployee) {

        testEmployeesQueue.addFirst(testEmployee);
    }

    public static Optional<TestEmployee> removeFirstEmployee() {

        return Optional.ofNullable(testEmployeesQueue.pollFirst());
    }

    public static Optional<TestEmployee> removeLastEmployee() {

        return Optional.ofNullable(testEmployeesQueue.pollLast());
    }

    public static Optional<TestEmployee> peekFirstEmployee() {
        return Optional.ofNullable(testEmployeesQueue.peekFirst());
    }

    public static Optional<TestEmployee> peekLastEmployee() {
        return Optional.ofNullable(testEmployeesQueue.peekLast());
    }

    //Zadanie 8
    @Test
    public void shouldReturnOldestActiveEmployeeWhenMultipleActiveExist() {

        List<TestEmployee> testEmployees1 = List.of(
                new TestEmployee("Anna", 28, "QA Engineer", true,
                        new Address("Warszawa", "Polna")),
                new TestEmployee("Bartek", 34, "Java Developer", true,
                        new Address("Krakow", "Dluga")),
                new TestEmployee("Celina", 25, "Manual Tester", false,
                        new Address("Gdansk", "Morska")),
                new TestEmployee("Daniel", 31, "QA Engineer", true,
                        new Address(null, "Lipowa")),
                new TestEmployee("Ewa", 29, "Java Developer", false,
                        new Address("Warszawa", "Lesna")),
                new TestEmployee("Filip", 38, "QA Engineer", true,
                        new Address("Gdansk", "Krotka"))
        );

        Assertions.assertEquals("Filip", findOldestActive(testEmployees1).map(e -> e.name()).orElse("There are no active employees"));
    }

    @Test
    public void shouldReturnOldestActiveEmployeeWhenOldestOverallIsInactive() {

        List<TestEmployee> testEmployees2 = List.of(
                new TestEmployee("Anna", 28, "QA Engineer", true,
                        new Address("Warszawa", "Polna")),
                new TestEmployee("Bartek", 34, "Java Developer", true,
                        new Address("Krakow", "Dluga")),
                new TestEmployee("Celina", 25, "Manual Tester", false,
                        new Address("Gdansk", "Morska")),
                new TestEmployee("Daniel", 31, "QA Engineer", true,
                        new Address(null, "Lipowa")),
                new TestEmployee("Ewa", 29, "Java Developer", false,
                        new Address("Warszawa", "Lesna")),
                new TestEmployee("Filip", 38, "QA Engineer", false,
                        new Address("Gdansk", "Krotka"))
        );

        Assertions.assertEquals("Bartek", findOldestActive(testEmployees2).map(e -> e.name()).orElse("This is not the oldest active employee"));
    }

    @Test
    public void shouldReturnEmptyOptionalWhenNoEmployeeIsActive() {

        List<TestEmployee> testEmployees3 = List.of(
                new TestEmployee("Anna", 28, "QA Engineer", false,
                        new Address("Warszawa", "Polna")),
                new TestEmployee("Bartek", 34, "Java Developer", false,
                        new Address("Krakow", "Dluga")),
                new TestEmployee("Celina", 25, "Manual Tester", false,
                        new Address("Gdansk", "Morska")),
                new TestEmployee("Daniel", 31, "QA Engineer", false,
                        new Address(null, "Lipowa")),
                new TestEmployee("Ewa", 29, "Java Developer", false,
                        new Address("Warszawa", "Lesna")),
                new TestEmployee("Filip", 38, "QA Engineer", false,
                        new Address("Gdansk", "Krotka"))
        );

        Assertions.assertTrue(findOldestActive(testEmployees3).isEmpty());
    }

    @Test
    public void shouldReturnEmptyOptionalWhenEmployeeListIsEmpty() {

        List<TestEmployee> testEmployees4 = List.of();

        Assertions.assertTrue(findOldestActive(testEmployees4).isEmpty());
    }
}