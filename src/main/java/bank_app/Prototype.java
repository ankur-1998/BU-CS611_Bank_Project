package bank_app;

public interface Prototype<T> {
    T clone(T t);
}
