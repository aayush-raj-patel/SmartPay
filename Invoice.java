public class Invoice {
    private int id;
    private double amount;
    private boolean isPaid;

    public Invoice(int id, double amount) {
        this.id = id;
        this.amount = amount;
        this.isPaid = false;
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public void markPaid() {
        isPaid = true;
    }
}