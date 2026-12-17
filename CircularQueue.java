package PrintJobQueueManagemen;

public class CircularQueue {



        private PrintJob[] queue;
        private int front;
        private int count;
        private int nextID;

        public CircularQueue() {
            queue = new PrintJob[4];
            front = 0;
            count = 0;
            nextID = 101;
        }

        public int size() {
            return count;
        }

        public boolean isEmpty() {
            return count == 0;
        }

        public boolean isFull() {
            return count == queue.length;
        }

        public int getCapacity() {
            return queue.length;
        }

        public int getRear() {
            if (isEmpty()) {
                return -1;
            }
            return (front + count - 1) % queue.length;
        }

        public void expandCapacity() {

            PrintJob[] newQueue =
                    new PrintJob[queue.length * 2];

            for (int i = 0; i < count; i++) {
                newQueue[i] =
                        queue[(front + i) % queue.length];
            }

            queue = newQueue;
            front = 0;

            System.out.println("Capacity expanded to: "
                    + queue.length);
        }

        public void enqueue(String studentName,
                            String documentName, int pages) {

            if (studentName == null || studentName.trim().isEmpty()
                    || documentName == null
                    || documentName.trim().isEmpty()
                    || pages <= 0) {

                System.out.println("Invalid job information!");
                return;
            }

            if (isFull()) {
                expandCapacity();
            }

            String jobID = "J" + nextID;
            nextID++;

            PrintJob job = new PrintJob(
                    jobID,
                    studentName.trim(),
                    documentName.trim(),
                    pages
            );

            int rear = (front + count) % queue.length;

            queue[rear] = job;
            count++;

            System.out.println("Job added: " + jobID);
        }

        public PrintJob dequeue() {

            if (isEmpty()) {
                System.out.println("Queue is empty!");
                return null;
            }

            PrintJob removedJob = queue[front];

            queue[front] = null;
            front = (front + 1) % queue.length;
            count--;

            System.out.println("Printed: " + removedJob);

            return removedJob;
        }

        public void displayAll() {

            if (isEmpty()) {
                System.out.println("No waiting print jobs.");
                return;
            }

            System.out.println("\nWaiting Print Jobs:");

            for (int i = 0; i < count; i++) {

                int index = (front + i) % queue.length;

                System.out.println(queue[index]);
            }
        }

        public static void main(String[] args) {

            CircularQueue myQueue = new CircularQueue();

            // Step 1
            System.out.println("STEP 1");

            System.out.println("Size: " + myQueue.size());
            System.out.println("Empty: " + myQueue.isEmpty());

            myQueue.dequeue();

            // Step 2
            System.out.println("\nSTEP 2");

            myQueue.enqueue("Warsame", "Assignment1.docx", 5);
            myQueue.enqueue("Ahmed", "Report.pdf", 3);
            myQueue.enqueue("Hassan", "Research.docx", 10);
            myQueue.enqueue("Ali", "Notes.pdf", 4);

            System.out.println("Size: " + myQueue.size());
            System.out.println("Full: " + myQueue.isFull());
            System.out.println("Capacity: " + myQueue.getCapacity());

            // Step 3
            System.out.println("\nSTEP 3");

            myQueue.dequeue();
            myQueue.dequeue();

            System.out.println("Size: " + myQueue.size());

            // Step 4
            System.out.println("\nSTEP 4");

            myQueue.enqueue("Fatima", "Homework.pdf", 6);
            myQueue.enqueue("Amina", "Project.docx", 8);

            System.out.println("Size: " + myQueue.size());
            System.out.println("Front: " + myQueue.front);
            System.out.println("Rear: " + myQueue.getRear());

            // Step 5
            System.out.println("\nSTEP 5");

            myQueue.enqueue("Maryan", "Presentation.pptx", 12);

            System.out.println("Size: " + myQueue.size());
            System.out.println("Capacity: " + myQueue.getCapacity());

            // Step 6
            System.out.println("\nSTEP 6");

            myQueue.displayAll();

            System.out.println("\nDequeue All Jobs:");

            while (!myQueue.isEmpty()) {
                myQueue.dequeue();
            }

            System.out.println("Size: " + myQueue.size());
            System.out.println("Empty: " + myQueue.isEmpty());

            // Step 7
            System.out.println("\nSTEP 7");

            myQueue.expandCapacity();

            System.out.println("Capacity: " + myQueue.getCapacity());
            System.out.println("Size: " + myQueue.size());
        }
    }


