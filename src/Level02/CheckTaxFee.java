package Level02;

public class CheckTaxFee {
    public double taxFee(double income) {
        double taxFee;

        if (income <= 5_000_000) {
            taxFee = income * 0.05;
        } else if (income <= 10_000_000) {
            taxFee = income * 0.10;
        } else if (income <= 18_000_000) {
            taxFee = income * 0.15;
        } else if (income <= 32_000_000) {
            taxFee = income * 0.20;
        } else if (income <= 52_000_000) {
            taxFee = income * 0.25;
        } else if (income <= 80_000_000) {
            taxFee = income * 0.30;
        } else {
            taxFee = income * 0.35;
        }

        return taxFee;
    }
}
