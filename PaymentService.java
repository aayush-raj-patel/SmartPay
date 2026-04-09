public class PaymentService {

    public static void payInvoice(BankAccount acc, Invoice inv) {

        if (inv.isPaid()) {
            System.out.println("Invoice already paid!");
            return;
        }

        if (acc.withdraw(inv.getAmount())) {
            inv.markPaid();
            System.out.println(" Payment Successful!");
        } else {
            System.out.println(" Insufficient Balance!");
        }
    }
}