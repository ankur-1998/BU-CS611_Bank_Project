//package model;
//
//public class Main {
//    public static void main(String[] args) {
//        BankAccount checking = new CheckingAccount("CHK123", 1000.00);
//        BankAccount savings = new SavingsAccount("SAV123", 500.00);
//
//        try {
//            checking.deposit(500);
//            checking.withdraw(200);
//            savings.deposit(300);
//            savings.withdraw(100);
//            ((SavingsAccount) savings).applyInterest();
//            System.out.println("Checking account balance: " + checking.getBalance());
//            System.out.println("Savings account balance: " + savings.getBalance());
//        } catch (InsufficientFundsException e) {
//            System.err.println(e.getMessage());
//        }
//    }
//}
