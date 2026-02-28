package main;

import java.util.*;

public class EmployeeUtil {
    private static Random rand = new Random();

    public static String generateCode(List<Employee> employees) {
        String code;
        do {
            char a = (char) ('A' + rand.nextInt(26));
            char b = (char) ('A' + rand.nextInt(26));
            int num = 1000 + rand.nextInt(9000);
            code = a + "" + b + "-" + num;
        } while (isDuplicate(code, employees));
        return code;
    }

    private static boolean isDuplicate(String code, List<Employee> employees) {
        for (Employee e : employees) {
            if (e.getCode().equals(code)) return true;
        }
        return false;
    }

    public static double baseSalary(String position) {
        return switch (position) {
            case "Manager" -> 8000000;
            case "Supervisor" -> 6000000;
            default -> 4000000;
        };
    }
}