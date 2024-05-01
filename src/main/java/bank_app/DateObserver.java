package bank_app;


// All classes that need to be notified of a date change should implement this interface.
public interface DateObserver {
    
    void updateDate();
}
