package Interface;

import Inheritance.Payment;

public class Polymorphism {
    interface PaymentMethod{
        void processPayment();
    }
    static class CardPayment implements PaymentMethod {
        @Override
        public void processPayment(){
            System.out.println("Card payment processed successfully");
        }
    }
    static class UPIPayment implements PaymentMethod{
        @Override
        public void processPayment() {
            System.out.println("UPI payment processed successfully");
        }
    }
    public static void main(String[] args){
        PaymentMethod payment;
        payment=new CardPayment();
        payment.processPayment();
        payment=new UPIPayment();
        payment.processPayment();
    }
}
