package taxes;

public class UsnIncomeMinusExpense extends TaxSystem {
    @Override
    public int calcTaxFor(int debit, int credit) {
        int diff = debit - credit;
        if (diff <= 0) {
            return 0;
        }
        return diff * 15 / 100;
    }
}