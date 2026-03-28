/**
 *  Java program to set system properties up.
 */


package com.myproperties;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Printing System properties to console.
        System.out.println(System.getProperty("java.version")); // Output: 25.0.2
        System.out.println(System.getProperty("java.vendor")); // Output: Oracle Corporation

        // Setting properties up.
        System.setProperty("demo", "java core");

        // Printing new property to console.
        System.out.println(System.getProperty("demo")); // Output: java core

        // Printing other properties to console.
        System.out.println(System.getProperty("file.separator")); // Output: /
        System.out.println(System.getProperty("java.class.path")); // Output: ../production/MySystemProperties
        System.out.println(System.getProperty("java.home")); // Output: ../JavaVirtualMachines/jdk-25.jdk/Contents/Home
        System.out.println("user.name"); // Output:

    }
}