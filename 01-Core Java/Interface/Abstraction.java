package Interface;

import Inheritance.Payment;

public  class Abstraction {
    static abstract  class PaymentMethod{
        int paymentId;
        abstract void processPayment();
        public void displayStatus(){
            System.out.println("Payment completed successfully");
        }
    }
     static class CardPayment extends PaymentMethod{
        {paymentId=12;}
        @Override
        void processPayment() {
            System.out.println("Card payment was initiated with the payment id "+paymentId);
        }
    }
    static class UPIPayment extends PaymentMethod{
        {paymentId=34;}
        @Override
        void processPayment() {
            System.out.println("UPI payment was initiated with the payment id "+paymentId);
        }
    }
    public static void main(String[] args){
        PaymentMethod pm = new CardPayment();
        pm.processPayment();
        pm.displayStatus();
        PaymentMethod pm1=new UPIPayment();
        pm1.processPayment();
        pm1.displayStatus();
    }

}
