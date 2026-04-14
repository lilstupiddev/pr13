package ua.university;

public class Demo {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Unsafe");
        runTest(new UnsafeInventory(100));

        System.out.println("Safe");
        runTest(new SynchronizedInventory(100));

        System.out.println("test");
        stressTest();
    }

    static void runTest(Inventory inventory) throws InterruptedException {

        Runnable task = () -> inventory.reserve(60);

        Thread t1 = new Thread(task, "t1");
        Thread t2 = new Thread(task, "t2");

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Remaining: " + inventory.available());
    }

    static void stressTest() throws InterruptedException {

        int violations = 0;

        for (int i = 0; i < 300; i++) {

            Inventory inventory = new UnsafeInventory(100);

            Thread t1 = new Thread(() -> inventory.reserve(60));
            Thread t2 = new Thread(() -> inventory.reserve(60));

            t1.start();
            t2.start();

            t1.join();
            t2.join();

            if (inventory.available() < 0) {
                violations++;
            }
        }

        System.out.println("< 0:" + violations);
    }




//    static void stressTest() throws InterruptedException {
//        int violations = 0;
//
//        for (int i = 0; i < 300; i++) {
//            Inventory inv = new UnsafeInventory(100);
//
//            Thread t1 = new Thread(() -> inv.reserve(60));
//            Thread t2 = new Thread(() -> inv.reserve(60));
//
//            t1.start();
//            t2.start();
//
//            t1.join();
//            t2.join();
//
//            if (inv.available() < 0) {
//                violations++;
//            }
//        }
//
//        System.out.println("<0: " + violations);
//    }


}