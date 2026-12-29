package org.orange_hrm.other_homeworks;

import java.util.HashMap;
import java.util.Map;

public class MapHW {

    public static void main(String[] args) {
        Map<String, Map<String, String>> testResults = Map.of(
                "Login", Map.of(
                        "LOGIN-01", "PASSED",  // Logowanie poprawnymi danymi
                        "LOGIN-02", "FAILED",  // Logowanie błędnym hasłem
                        "LOGIN-03", "PASSED"   // Logowanie z pustym hasłem
                ),
                "PIM", Map.of(
                        "PIM-01", "PASSED",    // Dodanie pracownika
                        "PIM-02", "FAILED",    // Edycja danych pracownika
                        "PIM-03", "SKIPPED"    // Usunięcie pracownika
                ),
                "Leave", Map.of(
                        "LEAVE-01", "PASSED",  // Złożenie wniosku urlopowego
                        "LEAVE-02", "PASSED",  // Wyświetlenie wniosku na liście
                        "LEAVE-03", "SKIPPED"  // Anulowanie wniosku
                )
        );

        Map<String, String> loginResults = new HashMap<>(testResults.get("Login"));

        //Task 1:

        System.out.println("Task 1");
        System.out.println("LOGIN-01: " + loginResults.get("LOGIN-01"));
        System.out.println("LOGIN-02: " + loginResults.get("LOGIN-02"));


        //Task 2:
        System.out.println("Task 2");
        System.out.println("Does map contains test LOGIN-03 -> " + loginResults.containsKey("LOGIN-03") + "\nDoes map contains test LOGIN-99 -> " + loginResults.containsKey("LOGIN-99") +
                "\nDoes map contains status FAILED -> " + loginResults.containsValue("FAILED") + "\nDoes map contains status SKIPPED -> " + loginResults.containsValue("PASSED"));

        //Task 3:
        loginResults.put("LOGIN-04", "SKIPPED");
        loginResults.replace("LOGIN-02", "PASSED");
        System.out.println("Task 3");
        System.out.println(loginResults);
    }
}

