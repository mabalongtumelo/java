import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = scanner.nextLine();
        System.out.println("Welcome\n" + name);

        System.out.print("What number of brands do you want?\n");
        int size = scanner.nextInt();
        scanner.nextLine(); // Consume the newline after the number.

        System.out.println("Enter your amount:");
        int pay = scanner.nextInt();
        showPayment(pay);

        String[] brands = new String[size];

        for (int i = 0; i < brands.length; i++) {
            System.out.println("Enter a brand:");
            brands[i] = scanner.nextLine();

            if (brands[i].equalsIgnoreCase("adidas")
                    || brands[i].equalsIgnoreCase("nike")
                    || brands[i].equalsIgnoreCase("puma")) {
                System.out.println("Purchasable");
            } else {
                System.out.println("Invalid brand");
            }
        }

        System.out.println("Your brands");
        for (String brand : brands) {
            System.out.println(brand);
        }

        scanner.close();
    }

    private static void showPayment(int pay) {
        System.out.printf("R%d%n", pay);
        if (pay <= 2000) {
            System.out.println("Your card has declined");
        } else {
            System.out.println("Nice purchase");
        }
    }
}
