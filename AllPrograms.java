/*
 * Java Developer Task 1: Environment Setup & Basic Syntax
 * ---------------------------------------------------------
 * All 10 required programs plus 2 bonus enhancements, combined into a
 * single file for convenience.
 *
 * NOTE ON RUNNING: Java only allows one PUBLIC class per file (and it must
 * match the filename), so none of the classes below are declared public.
 * Compile once, then run whichever class you want individually:
 *
 *   javac AllPrograms.java
 *   java HelloWorld
 *   java TemperatureConverter
 *   java PrimeCheckerInteractive
 *   java CircleDemo
 *   ...etc for any class name below
 */

// 1. Hello World & Environment Test
// Purpose: Validate Java installation and IDE configuration
class HelloWorld {
    public static void main(String[] args) {
        System.out.println("Hello World! JDK setup successful.");
    }
}

// 2. Temperature Converter
// Purpose: Convert Fahrenheit to Celsius using arithmetic operations
class TemperatureConverter {
    public static void main(String[] args) {
        double fahrenheit = 98.6;
        double celsius = (fahrenheit - 32) * 5 / 9;
        System.out.printf("%.2f°F = %.2f°C\n", fahrenheit, celsius);
    }
}

// 3. EvenOdd Checker
// Purpose: Determine if a number is even or odd
class EvenOddChecker {
    public static void main(String[] args) {
        int number = 27;
        System.out.println(number % 2 == 0 ? "Even" : "Odd");
    }
}

// 4. Multiplication Table
// Purpose: Generate multiplication tables using loops
class MultiplicationTable {
    public static void main(String[] args) {
        int num = 5;
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d x %d = %d\n", num, i, num * i);
        }
    }
}

// 5. Digit Counter
// Purpose: Count digits in an integer using while-loop
class DigitCounter {
    public static void main(String[] args) {
        int number = 12345, count = 0;
        while (number != 0) {
            number /= 10;
            count++;
        }
        System.out.println("Total digits: " + count);
    }
}

// 6. Fibonacci Series
// Purpose: Generate number sequence where each number is the sum of the two preceding ones
class FibonacciSeries {
    public static void main(String[] args) {
        int n = 10, t1 = 0, t2 = 1;
        System.out.print("Fibonacci Series: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(t1 + " ");
            int sum = t1 + t2;
            t1 = t2;
            t2 = sum;
        }
    }
}

// 7. Prime Number Checker
// Purpose: Determine if a number is prime
class PrimeChecker {
    public static void main(String[] args) {
        int num = 29;
        boolean isPrime = true;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                isPrime = false;
                break;
            }
        }
        System.out.println(num + (isPrime ? " is prime" : " is not prime"));
    }
}

// 8. Day Finder
// Purpose: Map integer values to weekday names
class DayFinder {
    public static void main(String[] args) {
        int day = 3;
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
            default -> System.out.println("Invalid day");
        }
    }
}

// 9. Array Operations
// Purpose: Perform calculations on array elements
class ArrayOperations {
    public static void main(String[] args) {
        int[] numbers = {5, 2, 9, 1, 5};
        int sum = 0;
        for (int n : numbers) {
            sum += n;
        }
        System.out.println("Array sum: " + sum);
    }
}

// 10. Circle Operations
// Purpose: Calculate circle properties using methods
class CircleOperations {
    public static void main(String[] args) {
        double radius = 7.5;
        System.out.printf("Circumference: %.2f\n", calculateCircumference(radius));
        System.out.printf("Area: %.2f\n", calculateArea(radius));
    }

    static double calculateCircumference(double r) {
        return 2 * Math.PI * r;
    }

    static double calculateArea(double r) {
        return Math.PI * r * r;
    }
}

// Enhancement: Prime Checker with user input
// Purpose: Transition from static values to interactive programs using Scanner
class PrimeCheckerInteractive {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Enter a number to check if it's prime: ");
        int num = scanner.nextInt();

        if (num < 2) {
            System.out.println(num + " is not prime (numbers less than 2 are not prime).");
        } else {
            boolean isPrime = true;
            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            System.out.println(num + (isPrime ? " is prime" : " is not prime"));
        }

        scanner.close();
    }
}

// Enhancement: OOP-style Circle class
// Purpose: Convert CircleOperations from static methods into a reusable object
class Circle {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double calculateCircumference() {
        return 2 * Math.PI * radius;
    }

    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return String.format("Circle[radius=%.2f, circumference=%.2f, area=%.2f]",
                radius, calculateCircumference(), calculateArea());
    }
}

// Enhancement: Demo for the OOP-style Circle class
class CircleDemo {
    public static void main(String[] args) {
        Circle circle = new Circle(7.5);
        System.out.printf("Circumference: %.2f\n", circle.calculateCircumference());
        System.out.printf("Area: %.2f\n", circle.calculateArea());
        System.out.println(circle);

        circle.setRadius(10);
        System.out.println("After resizing: " + circle);
    }
}
