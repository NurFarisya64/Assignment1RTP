import java.util.concurrent.ConcurrentLinkedQueue;
class ConcurrentQueue {
    public static void main (String[] args){

        ConcurrentLinkedQueue<String>queue = new ConcurrentLinkedQueue<>();

        //Add registration requests into the queue
        queue.offer("S1 = CS101");
        queue.offer("S2 = CS102");
        queue.offer("S3 = CS101");

        //Display the first request waiting to be processed
        System.out.println(queue.peek());

        //Process and remove requests one by one
        String request;

        while((request =queue.poll()) != null) {
            System.out.println("Processing " +request);
        }

        //Continue processing until the queue is empty
        System.out.println(queue.isEmpty());
    }
}
