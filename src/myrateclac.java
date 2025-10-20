import java.util.Scanner;

public class myrateclac {
    public static void  main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the constant");
        double constant = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter the normal rate");
        double normal_rate = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("Enter the cost");
        double cost = scanner.nextDouble();
        scanner.nextLine();

        System.out.print("What operation do you want to perform? ");
        String operation = scanner.nextLine();

        if (operation.equals("Q")){
            System.out.printf("(%f * %f) / %f = %f", cost, constant, normal_rate, (cost * constant) / normal_rate);
        } else {
            System.out.printf("%s is not a supported operation", operation);
        }


        // FINDING BUY/SELL RATE

        System.out.print("\nWhat operation do you want to perform? ");
        String operation2 = scanner.nextLine();
        if (operation2.equals("B")){
            System.out.printf("%f + %f = %f", normal_rate, cost, normal_rate + cost );

            System.out.print("\nEnter the new cost");

            double new_cost = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter the quantity");

            double quantity = scanner.nextDouble();
            scanner.nextLine();

            System.out.printf("(%f * %f) / %f = %f", new_cost, constant, quantity, (new_cost * constant) / quantity);

            System.out.print("\nEnter the my rate");

            double my_rate = scanner.nextDouble();
            scanner.nextLine();

            System.out.printf("(%f - %f) / 2 = %f", my_rate, normal_rate, (my_rate - normal_rate) / 2);

            System.out.print(" Enter the remainder");

            double remainder = scanner.nextDouble();
            scanner.nextLine();

            System.out.printf("(%f - %f)= %f", my_rate, remainder, (my_rate - remainder));
        } else if (operation2.equals("S")){
            System.out.printf("%f - %f = %f", cost, normal_rate, cost - normal_rate );

            System.out.print(" Enter the new cost");
            double new_cost = scanner.nextDouble();
            scanner.nextLine();

            System.out.print("Enter the quantity");
            double quantity = scanner.nextDouble();
            scanner.nextLine();

            System.out.printf("(%f * %f) / %f = %f", new_cost, constant, quantity, (new_cost * constant) / quantity);

            System.out.print("\nEnter my rate");

            double my_rate = scanner.nextDouble();
            scanner.nextLine();

            System.out.printf("(%f - %f) / 2 = %f", normal_rate, my_rate, (normal_rate - my_rate) / 2);

            System.out.print( "\nEnter the remainder"  );

            double remainder = scanner.nextDouble();
            scanner.nextLine();

            System.out.printf("(%f + %f)= %f", my_rate, remainder, (my_rate + remainder));
        } else {
            System.out.printf("%s is not a supported operation", operation2);
        }
    }
}
