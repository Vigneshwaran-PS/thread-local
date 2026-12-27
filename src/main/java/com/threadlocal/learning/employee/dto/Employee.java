package com.threadlocal.learning.employee.dto;

public class Employee {


    private static final ThreadLocal<String> name = new ThreadLocal<>();

    public static String getName() {
        return name.get();
    }

    public static void setName(String value) {
        name.set(value);
    }

    public static void clear() {
        name.remove();
    }
}
