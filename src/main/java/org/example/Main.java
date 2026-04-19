package org.example;

public class Hello {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            String output = "Hello, ";

            for (String name : args) {
                output += name + ", ";
            }

            // remove trailing ", "
            output = output.substring(0, output.length() - 2);

            System.out.println(output);
        }
    }
}