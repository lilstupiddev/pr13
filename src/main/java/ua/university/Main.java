package ua.university;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<Order> orders = List.of(
                new Order(1, 1000),
                new Order(2, 2000),
                new Order(3, 500),
                new Order(4, 300)
        );

        final int[] sum = {0};
        final int[] max = {Integer.MIN_VALUE};

        Runnable sumTask = () -> {
            int localSum = orders.stream()
                    .mapToInt(Order::totalCents)
                    .sum();
            sum[0] = localSum;
        };

        Runnable maxTask = () -> {
            int localMax = orders.stream()
                    .mapToInt(Order::totalCents)
                    .max()
                    .orElse(0);
            max[0] = localMax;
        };

        TaskRunner.runAndWait(List.of(sumTask, maxTask));

        System.out.println("сума - : " + sum[0]);
        System.out.println("максимум - : " + max[0]);
    }
}