public class BackgroundJob {

    public static void main(String[] args) {

        Runnable task = new Runnable() {
            public void run() {
                System.out.println("Task is running...");
            }
        };
        task.run();
    }
}