import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.List;

public class Main {
    static void showAllTransactions(TransactionService service){
        List<Transaction> all = service.getAllTransactions();
        if(all.isEmpty()){
            System.out.println("List is empty");
            return;
        }
        String format = "%-4s%-12s%-9s%-12s%10s  %s%n";
        System.out.println("-".repeat(60));
        System.out.printf(format, "ID", "Date", "Type", "Category", "Amount", "Description");
        System.out.println("-".repeat(60));
        for (Transaction t : all) {
            System.out.printf("%-4d%-12s%-9s%-12s%10.2f  %s%n",
                    t.getId(), t.getDate(), t.getType(), t.getCategory(),
                    t.getAmount(), t.getDescription());
        }
        System.out.println("-".repeat(60));
    }

    static void showIncExpBal(TransactionService service){
        System.out.printf("Income:   %.2f%n", service.getTotalIncome());
        System.out.printf("Expenses: %.2f%n", service.getTotalExpenses());
        System.out.printf("Balance:  %.2f%n", service.getBalance());
    }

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

       Scanner sc = new Scanner(System.in);
       int cmd = -1;
       while(cmd != 0){
           try{
               System.out.println("=== Personal Finance Tracker ===");
               System.out.println("1. Add transaction\n" + "2. Show all transactions\n" + "3. Show income, expenses and balance\n" + "0. Exit");
               System.out.print("Choose an option: ");
               String input = sc.nextLine();
               cmd = Integer.parseInt(input.trim());
               switch (cmd){
                    case 1:
                        break;
                    case 2:
                        showAllTransactions(service);
                        break;
                    case 3:
                        showIncExpBal(service);
                        break;
                    case 0:
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("wrong option");
                        break;
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a number");
            }

        }
        sc.close();
    }
}
