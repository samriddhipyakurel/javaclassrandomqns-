public class LoopDemo {
    public static void main(String[] args) {
        System.out.println("=== For Loop: Print 1 to 10 ===");
        for (int i = 1; i <= 10; i++) {
            System.out.print(i + (i < 10 ? " " : "\n"));
        }

        int sum = 0;
        int i = 1;
        while (i <= 10) {
            sum += i;
            i++;
        }
        System.out.println("\n=== While Loop: Sum of 1 to 10 ===");
        System.out.println("Sum = " + sum);

        int even = 2;
        System.out.println("\n=== Do-While Loop: Even numbers 1 to 10 ===");
        do {
            System.out.print(even + (even < 10 ? " " : "\n"));
            even += 2;
        } while (even <= 10);

        System.out.println("\n=== Nested Loops: Multiplication Table ===");
        for (int row = 1; row <= 10; row++) {
            for (int col = 1; col <= 10; col++) {
                System.out.printf("%-4d", row * col);
            }
            System.out.println();
        }
    }
}
