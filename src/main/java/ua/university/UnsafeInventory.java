package ua.university;

public class UnsafeInventory implements Inventory {
    private int stock;

    public UnsafeInventory(int initial) {
        this.stock = initial;
    }

    @Override
    public boolean reserve(int amount) {
        if (stock >= amount) {
            stock -= amount;
            return true;
        }
        return false;
    }

    @Override
    public int available() {
        return stock;
    }
}