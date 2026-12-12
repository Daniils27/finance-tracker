import java.math.BigDecimal;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.List;

public class Main {
    static long nextId = 1;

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

    static void addTransactionFromInput(TransactionService service, Scanner sc){
        System.out.print("Type of transaction (1. Income; 2. Expense): ") ;
        int type = Integer.parseInt(sc.nextLine().trim());
        TransactionType transactionType;
        switch (type){
            case 1:
                transactionType = TransactionType.INCOME;
                break;
            case 2:
                transactionType = TransactionType.EXPENSE;
                break;
            default:
                System.out.println("wrong option");
                return;
        }
        BigDecimal amount;
        try{
            System.out.print("Amount: ");
            String text = sc.nextLine().trim();
            amount = new BigDecimal(text);
            if (amount.compareTo(BigDecimal.ZERO) <= 0){
                System.out.println("The amount must be positive");
                return;
            }
        }
        catch(NumberFormatException e){
            System.out.println("Invalid amount");
            return;
        }

        String category;
        System.out.print("Category: ");
        category = sc.nextLine().trim();
        if(category.isEmpty()){
            System.out.println("category can not be empty");
            return;
        }

        String description;
        System.out.print("Description: ");
        description = sc.nextLine().trim();

        try {
            Transaction t = new Transaction(nextId++, amount, transactionType, category, description, LocalDate.now());
            service.addTransaction(t);
            System.out.println("Transaction added");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }


    }

    static void deleteTransactionFromInput(TransactionService service, Scanner sc){
        try{
            System.out.print("ID: ");
            long id = Long.parseLong(sc.nextLine().trim());
            if(service.deleteTransaction(id)){
                System.out.println("Transaction deleted");
            }
            else{
                System.out.println("No transaction with ID" + id + " found");
            }
        }
        catch (NumberFormatException e){
            System.out.println("ID must be a number");
        }

    }

    static void editTransactionFromInput(TransactionService service, Scanner sc){
          try{
              System.out.print("ID: ");
              long id = Long.parseLong(sc.nextLine().trim());

              Transaction old = service.getTransactionById(id);
              if (old == null) {
                  System.out.println("No transaction with ID " + id + " found");
                  return;
              }

              TransactionType transactionType = old.getType();
              System.out.println("Current Transaction Type: " + transactionType);
              System.out.print("New Transaction Type (1. Income; 2. Expense): ");
              String type = sc.nextLine().trim();

              switch(type){
                  case "":
                      break;
                  case "1":
                      transactionType = TransactionType.INCOME;
                      break;
                  case "2":
                      transactionType = TransactionType.EXPENSE;
                      break;
                  default:
                      System.out.println("Wrong option.");
                      return;
              }

              BigDecimal amount = old.getAmount();
              try{
                  System.out.println("Current amount: " + amount);
                  System.out.print("New amount: ");
                  String inputAmount = sc.nextLine().trim();
                  if(!inputAmount.isEmpty()){
                      amount = new BigDecimal(inputAmount);
                      if (amount.compareTo(BigDecimal.ZERO) <= 0) {
                          System.out.println("The amount must be positive");
                          return;
                      }
                  }
              }
              catch (NumberFormatException e) {
                  System.out.println("Input is invalid");
                  return;
              }

              String category = old.getCategory();
              System.out.println("Current category: " + category);
              System.out.print("New category: ");
              String inputCategory = sc.nextLine().trim();
              if (!inputCategory.isEmpty()){
                  category = inputCategory;
              }

              String description = old.getDescription();
              System.out.println("Current description: " + description);
              System.out.print("New description: ");
              String inputDescription = sc.nextLine().trim();
              if(!inputDescription.isEmpty()){
                  description = inputDescription;
              }

              try {
                  Transaction t = new Transaction(old.getId(), amount, transactionType, category, description, old.getDate());
                  if (service.updateTransaction(t)) {
                      System.out.println("Transaction updated");
                  }
              } catch (IllegalArgumentException e) {
                  System.out.println("Error: " + e.getMessage());
              }

          }
          catch(NumberFormatException e){
              System.out.println("ID must be a number");
          }
    }

    public static void main(String[] args){
       TransactionService service = new TransactionService();

       Scanner sc = new Scanner(System.in);
       int cmd = -1;
       while(cmd != 0){
           try{
               System.out.println("=== Personal Finance Tracker ===");
               System.out.println("1. Add transaction\n" + "2. Show all transactions\n" + "3. Show income, expenses and balance\n" + "4. Delete transaction\n" + "5. Edit transaction\n" + "0. Exit");
               System.out.print("Choose an option: ");
               String input = sc.nextLine();
               cmd = Integer.parseInt(input.trim());
               switch (cmd){
                    case 1:
                        addTransactionFromInput(service, sc);
                        break;
                    case 2:
                        showAllTransactions(service);
                        break;
                    case 3:
                        showIncExpBal(service);
                        break;
                    case 4:
                        deleteTransactionFromInput(service, sc);
                        break;
                    case 5:
                        editTransactionFromInput(service, sc);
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
