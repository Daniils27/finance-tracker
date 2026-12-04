import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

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

       //TransactionService service = new TransactionService();
        //service.addTransaction(salary);
        //service.addTransaction(t);
        //System.out.println(service.getBalance());
        //System.out.println(service.getTotalExpenses());
        //System.out.println(service.getTotalIncome());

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
                        break;
                    case 3:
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
