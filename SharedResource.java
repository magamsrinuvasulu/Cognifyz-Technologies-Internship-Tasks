public class Main{
    public static void main(String[] args)
            throws InterruptedException {
        SharedResource resource = new SharedResource();
        MyThread t1 = new MyThread(resource);
        MyThread t2 = new MyThread(resource);
        MyThread t3 = new MyThread(resource);
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();
        System.out.println("Final Count: "
                + resource.getCount());
    }
}
public class SharedResource{
    private int count = 0;
    // Synchronized method
    public synchronized void increment() {

        count++;
    }
    public int getCount() {
        return count;
    }
}