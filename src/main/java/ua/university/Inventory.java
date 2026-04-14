package ua.university;

public interface Inventory  {
    boolean reserve(int amount);
    int available();
}
