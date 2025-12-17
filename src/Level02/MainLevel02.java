package Level02;

public class MainLevel02 {
    public static void main(String[] args) {
        CheckIncome inputIncome = new CheckIncome();
        double validIncome = inputIncome.checkValidInput();

        // Nếu thu nhập không hợp lệ → dừng chương trình
        if (validIncome == -1) {
            return;
        }

        System.out.printf("Your income in a year is: %,.0f%n", validIncome);

        CheckTaxFee checkTax = new CheckTaxFee();
        double tax = checkTax.taxFee(validIncome);

        System.out.printf("Tax Fee is: %,.0f%n", tax);
    }
}
