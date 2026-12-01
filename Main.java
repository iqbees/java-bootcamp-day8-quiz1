import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Write a Java program that accept three numbers from the user and print the largest number.

        Scanner in = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = in.nextInt();

        System.out.print("Enter second number: ");
        int num2 = in.nextInt();

        System.out.print("Enter third number: ");
        int num3 = in.nextInt();

        int largestNumber;
        if (num1 > num2 && num1 > num3) {
            largestNumber = num1;
        } else if (num2 > num3) {
            largestNumber = num2;
        } else {
            largestNumber = num3;
        }

        System.out.println("The largest number is: " + largestNumber);

        // 2. Write a Java program that accept a String and a number from the user, then print the character at the given index (the number).

        System.out.print("Enter a string: ");
        in.nextLine();
        String str = in.nextLine();

        System.out.print("Enter the index: ");
        int index = in.nextInt();

        if (index >= 0 && index < str.length()) {
            System.out.println(str.charAt(index));
        } else {
            System.out.println("Index out of bounds");
        }

        // 3. Write a Java program that allows the user to enter numbers repeatedly until they choose to stop, then displays the total sum of all entered numbers.

        int sum = 0;
        while (true) {
            System.out.print("Enter a number to add it to the sum: ");
            int number = in.nextInt();

            sum += number;

            System.out.print("Do you want to stop and print the total sum? (y/n): ");
            String answer = in.next();

            if (answer.equalsIgnoreCase("y")) {
                break;
            }
        }

        System.out.println("The sum of all entered numbers is: " + sum);

        // 4. Write a Java program to determine whether each number in a given array is positive or negative.

        int[] numbers = {10, -21, 30, 31, -25};

        for (int num : numbers) {
            if (num > 0) {
                System.out.println(num + " is a positive number");
            } else {
                System.out.println(num + " is a negative number");
            }
        }

        // 5. Write a Java program to find the shortest word in a given array of strings.

        String[] words = {"Tuwaiq", "Bootcamp", "Student", "JAVA"};

        String shortestWord = words[0];
        for (int i = 1; i < words.length; i++) {
            String currentWord = words[i];
            if (currentWord.length() < shortestWord.length()) {
                shortestWord = currentWord;
            }
        }

        System.out.println(shortestWord);
    }
}
