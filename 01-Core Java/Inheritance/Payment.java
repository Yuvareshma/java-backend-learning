package Inheritance;

public class Payment {

        private int paymentID;
        private double amount;
        private String status;

        public Payment(int paymentID, double amount, String status) {
            this.paymentID = paymentID;
            this.amount = amount;
            this.status = status;
        }

        public void displayPaymentDetails() {
            System.out.println("Payment ID : " + paymentID + " | " + "Amount : " + amount + " | " + "Status : " + status);
        }

        public double getAmount() {
            return amount;
        }

        public String getStatus() {
            return status;
        }

        public int getPaymentID() {
            return paymentID;
        }
    }


    class UPIPayment extends Payment {
        private String UPIId;

        public UPIPayment(int paymentId, double amount, String status, String upiId) {
            super(paymentId, amount, status);
            this.UPIId = upiId;
        }

        public void display() {
            displayPaymentDetails();
            System.out.println("UPI id : " + UPIId);
        }
    }

    class CashPayment extends Payment {
        private String cash;

        public CashPayment(int paymentId, double amount, String status, String cash) {
            super(paymentId, amount, status);
            this.cash = cash;
        }

        public void display() {
            displayPaymentDetails();
            System.out.println("Cash");
        }
    }

    class WalletPayment extends Payment {
        private String walletName;

        public WalletPayment(int paymentId, double amount, String status, String walletName) {
            super(paymentId, amount, status);
            this.walletName = walletName;
        }

        public void display() {
            displayPaymentDetails();
            System.out.println("Wallet : " + walletName);
        }
    }

     class CardPayment extends Payment {
        private String cardName;

        public CardPayment(int paymentId, double amount, String status, String cardName) {
            super(paymentId, amount, status);
            this.cardName = cardName;
        }

        public void display() {
            displayPaymentDetails();
            System.out.println("Card : " + cardName);
        }
    }

     class PaymentValidator {
        public boolean validateAmount(double amount) {
            if (amount > 0) {
                System.out.println("Payment amount is valid");
                return true;
            } else {
                System.out.println("Invalid payment amount");
                return false;
            }
        }
    }

    class PaymentProcessor {
        private PaymentValidator validtor;

        public PaymentProcessor() {
            this.validtor = new PaymentValidator();
        }

        public void processor(Payment payment) {
            double amt = payment.getAmount();
            if (validtor.validateAmount(amt))
                System.out.println("Payment Processing....");
            payment.displayPaymentDetails();
        }
    }
class Main{
    public static void main(String args[]) {
        CardPayment card = new CardPayment(123, 120.00, "Success", "Visa");
        UPIPayment upi = new UPIPayment(345, 230.00, "Success", "Yuva@bank");
        PaymentProcessor process = new PaymentProcessor();
        System.out.println("--------Card payment-----------");
        process.processor(card);
        System.out.println("--------Upi payment-----------");
        process.processor(upi);

    }

}


