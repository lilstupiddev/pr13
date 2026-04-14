package ua.university;

public class SynchronizedInventory implements Inventory {
    private int stock;
    private final Object lock = new Object();

    public SynchronizedInventory(int initial) {
        this.stock = initial;
    }

    @Override
    public boolean reserve(int amount) {
        synchronized (lock) {
            if (stock >= amount) {
                stock -= amount;
                return true;
            }
            return false;
        }
    }

    @Override
    public int available() {
        synchronized (lock) {
            return stock;
        }
    }
}