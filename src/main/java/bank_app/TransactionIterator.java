package bank_app;

import java.util.List;
import java.util.Iterator;

public class TransactionIterator implements Iterable<Transaction> {
    private List<Transaction> transactions;
    private int index;

    public TransactionIterator(List<Transaction> transactions) {
        this.transactions = transactions;
        this.index = 0;
    }

    public Iterator<Transaction> iterator() {
        return new Iterator<Transaction>() {
            public boolean hasNext() {
                return index < transactions.size();
            }

            public Transaction next() {
                return transactions.get(index++);
            }
        };
    }   
}
