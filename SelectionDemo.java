public class SelectionDemo {
    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        System.out.println(" if Statement ");
        if (num > 0) {
            System.out.println(num + " is positive");
        }

        System.out.print("Enter another number: ");
        int n = sc.nextInt();
        System.out.println("=== if-else Statement ===");
        if (n % 2 == 0) {
            System.out.println(n + " is even");
        } else {
            System.out.println(n + " is odd");
        }

        System.out.print("Enter marks: ");
        int marks = sc.nextInt();
        System.out.println("=== if-else-if Ladder ===");
        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 80) {
            System.out.println("Grade: B");
        } else if (marks >= 70) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: D");
        }

        System.out.print("Enter day (1-7): ");
        int day = sc.nextInt();
        System.out.println("=== Switch Statement ===");
        switch (day) {
            case 1: System.out.println("Day: Monday"); break;
            case 2: System.out.println("Day: Tuesday"); break;
            case 3: System.out.println("Day: Wednesday"); break;
            case 4: System.out.println("Day: Thursday"); break;
            case 5: System.out.println("Day: Friday"); break;
            case 6: System.out.println("Day: Saturday"); break;
            case 7: System.out.println("Day: Sunday"); break;
            default: System.out.println("Invalid day");
        }

        sc.close();
    }
}
