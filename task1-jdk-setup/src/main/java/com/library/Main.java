package com.library;

import java.io.IOException;
import java.util.Scanner;
import java.util.logging.*;

public class Main {
    private static final Logger LOG = Logger.getLogger(Main.class.getName());

    static String welcome(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name cannot be empty");
        return "Welcome to the Library Management System, " + name.trim() + "!";
    }

    public static void main(String[] args) {
        try {
            FileHandler file = new FileHandler("library.log", true);
            file.setFormatter(new SimpleFormatter());
            LOG.addHandler(file);
            LOG.setUseParentHandlers(false);
        } catch (IOException e) {
            LOG.warning("Cannot open log file: " + e.getMessage());
        }

        Scanner in = new Scanner(System.in);
        System.out.print("Enter your name: ");
        try {
            System.out.println(welcome(in.hasNextLine() ? in.nextLine() : ""));
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            LOG.warning(e.getMessage());
        }
    }
}
