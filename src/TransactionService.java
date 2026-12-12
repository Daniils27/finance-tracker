import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class TransactionService {
    private final List<Transaction> transactions = new ArrayList<>();

    public void addTransaction(Transaction t){
        transactions.add(t);
    }
    public List<Transaction> getAllTransactions(){
        return transactions;
    }
    public BigDecimal getTotalIncome(){
        BigDecimal total = BigDecimal.ZERO;
        for(Transaction t : transactions){
            if(t.getType()==TransactionType.INCOME){
                total = total.add(t.getAmount());
            }
        }
        return total;
    }
    public BigDecimal getTotalExpenses(){
        BigDecimal total2 = BigDecimal.ZERO;
        for(Transaction t: transactions){
            if(t.getType() == TransactionType.EXPENSE){
                total2 = total2.add(t.getAmount());
            }
        }
        return total2;
    }
    public BigDecimal getBalance(){
        return getTotalIncome().subtract(getTotalExpenses());
    }

    boolean deleteTransaction(long id){
        for(Transaction t : transactions){
            if(t.getId() == id){
                transactions.remove(t);
                return true;
            }

        }
        return false;
    }

    public boolean updateTransaction(Transaction updated){
        for(int i = 0; i < transactions.size(); i++){
            if(transactions.get(i).getId() == updated.getId()){
                transactions.set(i, updated);
                return true;
            }

        }
        return false;
    }

    public Transaction getTransactionById(long id){
        for(Transaction t : transactions){
            if(t.getId() == id){
                return t;
            }

        }
        return null;
    }
}
