import taxes.UsnIncome;
import taxes.UsnIncomeMinusExpense;

public class Main {
    public static void main(String[] args) {
        Company company = new Company("ООО Ромашка", new UsnIncome());
        company.shiftMoney(1000);
        company.shiftMoney(-300);
        company.payTaxes();

        company.setTaxSystem(new UsnIncomeMinusExpense());
        company.shiftMoney(1000);
        company.shiftMoney(-300);
        company.payTaxes();

        company.shiftMoney(200);
        company.shiftMoney(-500);
        company.payTaxes();
    }
}