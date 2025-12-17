package Level02;

import java.util.Scanner;

public class CheckIncome {
    public double checkValidInput() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Input your income: ");

        String input = sc.nextLine();
        double income;

        try {
            income = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            System.out.println("You inputted an invalid income amount");
            return -1;
        }

        if (income <= 0) {
            System.out.println("Invalid income (must be greater than 0)");
            return -1;
        }

        return income;
    }
}
