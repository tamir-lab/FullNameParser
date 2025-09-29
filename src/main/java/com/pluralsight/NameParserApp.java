package com.pluralsight;

import java.util.Scanner;

public class NameParserApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your full name. Please use specific format (Dana L. Wyatt or Dana Wyatt)");
        String firstName;
        String lastName;
        String middleName;
        String fullName = scanner.nextLine().trim();

        int firstSpacePosition = fullName.indexOf(" ");
        int lastSpacePosition = fullName.lastIndexOf(" ");
        middleName = fullName.substring(firstSpacePosition,lastSpacePosition).trim();

        firstName = fullName.substring(0,firstSpacePosition);
        lastName = fullName.substring(lastSpacePosition);

        if (!middleName.isEmpty() ){
             middleName = " " + middleName;
        }
        System.out.println(firstName + middleName + lastName);

        scanner.close();
    }
}
