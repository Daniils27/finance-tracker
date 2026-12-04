import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
    public static void main(String[] args){

        Transaction salary = new Transaction(
                1,
                new BigDecimal("1000.00"),
                TransactionType.INCOME,
                "SALARY",
                "October salary",
                LocalDate.now());

        Transaction t = new Transaction(
            1,
                new BigDecimal("25.50"),
                TransactionType.EXPENSE,
                "FOOD",
                "Lunch",
                LocalDate.now());

        TransactionService service = new TransactionService();
        service.addTransaction(salary);
        service.addTransaction(t);
        System.out.println(service.getBalance());
        System.out.println(service.getTotalExpenses());
        System.out.println(service.getTotalIncome());`
    }
}
