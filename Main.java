public class Main {

    public static void main(String[] args) {

        // Q18: Print star pattern
        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Q19: Print numbers from 1 to 15
        int number = 1;

        System.out.println("\nNumbers from 1 to 15:");

        while (number <= 15) {
            System.out.print(number + " ");
            number++;
        }

        // Q20: Print multiples of 5
        int x = 5;

        System.out.println("\n\nMultiples of 5:");

        while (x <= 50) {
            System.out.print(x + " ");
            x += 5;
        }

    }
}