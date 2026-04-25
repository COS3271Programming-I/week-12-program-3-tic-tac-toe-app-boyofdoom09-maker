package test;

import java.util.Scanner;

class Person {   // ← removed 'public'
    private String firstName;
    private String lastName;
    private String gender;
    private int age;
    private double weight;
    private double height;
    private String ethnicGroup;
    private String religion;

    public Person(String firstName, String lastName, String gender, int age, double weight, double height, String ethnicGroup, String religion) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.age = age;
        this.weight = weight;
        this.height = height;
        this.ethnicGroup = ethnicGroup;
        this.religion = religion;
    }

    public void greet() {
        System.out.println("Hello, my name is " + firstName + " " + lastName + ".");
    }

    public void pray() {
        System.out.println("I am praying.");
    }

    public void nap() {
        System.out.println("I am taking a nap.");
    }

    public void eat() {
        System.out.println("I am eating something.");
    }

    public String getName() {
        return firstName + " " + lastName;
    }

    public void setReligion(String religion) {
        this.religion = religion;
    }

    public void printInfo() {
        System.out.println("Name: " + getName());
        System.out.println("Gender: " + gender);
        System.out.println("Age: " + age);
        System.out.println("Weight: " + weight + " kg");
        System.out.println("Height: " + height + " m");
        System.out.println("Ethnic Group: " + ethnicGroup);
        System.out.println("Religion: " + religion);
    }
}

public class Im {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter gender: ");
        String gender = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();

        System.out.print("Enter weight (kg): ");
        double weight = scanner.nextDouble();

        System.out.print("Enter height (cm): ");
        double height = scanner.nextDouble();
        scanner.nextLine(); // consume newline

        System.out.print("Enter ethnic group: ");
        String ethnicGroup = scanner.nextLine();

        System.out.print("Enter religion: ");
        String religion = scanner.nextLine();

        Person person = new Person(firstName, lastName, gender, age, weight, height, ethnicGroup, religion);

        person.printInfo();
        
        boolean running = true;

        while (running) {
            System.out.println("\nType a command (info, greet, eat, nap, pray, religion, exit):");
            String command = scanner.nextLine().toLowerCase();

            switch (command) {
                case "info":
                    person.printInfo();
                    break;
                case "greet":
                    person.greet();
                    break;
                case "eat":
                    person.eat();
                    break;
                case "nap":
                    person.nap();
                    break;
                case "pray":
                    person.pray();
                    break;
                case "religion":
                    System.out.print("Enter new religion: ");
                    String newReligion = scanner.nextLine();
                    person.setReligion(newReligion);
                    System.out.println("Religion updated.");
                    break;
                case "exit":
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("Unknown command.");
            }
        }
        scanner.close();
    }
}
