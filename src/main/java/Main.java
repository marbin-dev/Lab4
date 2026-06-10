import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

//        1. Day salary problem
        System.out.println("How many hours did you work this week?");
        float hoursWorked = scanner.nextFloat();
        if (hoursWorked > 8) {
            float salary = 8 * 10;
            float extraTime = (hoursWorked - 8) * 15;
            float totalSalary = salary + extraTime;
            System.out.println("Your total salary plus your extra Time is: " + totalSalary);
        } else if (hoursWorked <= 8) {
            float totalWork = hoursWorked * 10;
            System.out.println("Your total pay, no overtime is: " + totalWork);
        } else {
            System.err.println("Invalid input");
        }
        System.out.println("""
                
                """);

//            2. TV price problem
        System.out.println("What is the price of the TV? ");
        double tvPrice = scanner.nextFloat();

        double withTaxes = tvPrice * 1.10;

        if (withTaxes > 999) {
            double discountPrice = withTaxes * 0.95;

            System.out.println("You get 5% a discount, your total is: " + discountPrice);
        } else {
            System.out.println("Your total is: " + withTaxes);
        }
        System.out.println("""
                
                """);
//            3. Even odd problem
        System.out.println("Write a number: ");
        int evenOrOdd = scanner.nextInt();

        if (evenOrOdd % 2 == 0) {
            System.out.println("Your number is even");
        } else {
            System.out.println("Your number is odd");
        }
        System.out.println("""
                
                """);
//        4. POS/NEG problem
        System.out.println(" Write a positive or negative number: ");
        int number = scanner.nextInt();
        String nextLine = scanner.nextLine();

        if (number < 0) {
            System.out.println("Your number is negative");
        } else {
            System.out.println("Your number is positive");
        }
        System.out.println("""
                
                """);

//        5. Conversion Problem
        System.out.println("""
                 CONVERSION
                
                 1) inches to feet
                 2) feet to inches
                
                choose an option.
                """);
        String choice = scanner.nextLine();

        switch (choice) {
            case "1":
                System.out.println("Enter number of inches:");
                double inches = scanner.nextDouble();
                double feet = inches / 12;
                System.out.println("In feet is : " + feet);
                break;
            case "2":
                System.out.println("Enter the number of Feet:");
                double feet2 = scanner.nextDouble();
                double inches2 = feet2 * 12;
                System.out.println(" In inches is: " + inches2);
                break;
            default:
                System.err.println("Invalid option bro");
                break;
        }
 String nextLine2 = scanner.nextLine();
//        6. Circle problem

        System.out.println("""
                 CIRCLE PROBLEM
                
                 1) Find Area
                 2) Find Circumference
                 3) Find both
                
                
                """);
        String choice2 = scanner.nextLine();

        switch (choice2) {
            case "1":
                System.out.println(" What is the Radius? ");
                double answer1 = scanner.nextDouble();
                double area = Math.PI * answer1 * answer1;
                System.out.println("The area is: " + area);
                break;
            case "2":
                System.out.println("What is the Radius? ");
                double answer2 = scanner.nextDouble();
                double circumference = Math.PI * answer2;
                System.out.println("The circumference is: " + circumference);
                break;
            case "3":
                System.out.println(" What is the Radius? ");
                double radius = scanner.nextDouble();
                double area2 = Math.PI * radius * radius;
                double circumference2 = Math.PI * radius;
                System.out.println("Your Area is: " + area2 + " And your circumference is:  " + circumference2);
                break;
            default:
                System.err.println("no valid");
        }
    }
}
