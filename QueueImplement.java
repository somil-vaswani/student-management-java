
class QueueLinked {
    class Node {
        int data;
        Node next;

        Node(int new_data) {
            data = new_data;
            next = null;
        }
    }

    private Node front;
    private Node rear;

    public QueueLinked() {
        front = rear = null;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void push(int new_data) {
        Node new_node = new Node(new_data);
        if (isEmpty()) {
            front = rear = new_node;
            return;
        }
        rear.next = new_node;
        rear = new_node;
    }

    public int poll() {
        if (isEmpty()) {
            return -1;
        }
        Node temp = front;
        front = front.next;
        if (front == null)
            rear = null;
        return temp.data;
    }

    public void printQueue() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        Node temp = front;
        System.out.print("Current Queue: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public int peek() {
        return front.data;
    }
}

class QueueArr {
    private int[] arr;
    private int rearindex;

    public QueueArr(int capacity) {
        arr = new int[capacity];
        rearindex = -1;
    }

    public boolean isEmpty() {
        return rearindex == -1;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }
        return arr[0];
    }

    public int poll() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }
        int x = arr[0];
        for (int i = 0; i < rearindex; i++) {
            arr[i] = arr[i + 1];
        }
        rearindex--;
        return x;
    }

    public void push(int x) {
        if (rearindex == arr.length - 1) {
            System.out.println("Queue is Full");
            return;
        }
        arr[++rearindex] = x;
    }

    public void printQueue() {
        System.out.print("Current Queue: ");
        for (int i = 0; i <= rearindex; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
}

class QueueCirArray {
    private int[] arr;
    private int front, size;

    public QueueCirArray(int capacity) {
        arr = new int[capacity];
        size = 0;
        front = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int peek() {
        if (size == 0)
            return -1;
        return arr[front];
    }

    public void printQueue() {
        System.out.print("Current Queue: [ ");
        if (front + size <= arr.length) {
            for (int i = front; i <= (front + size - 1) % arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
        } else {
            for (int i = front; i <= arr.length - 1; i++) {
                System.out.print(arr[i] + " ");
            }
            for (int i = 0; i <= (front + size - 1) % arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println("]");
    }

    public int getRear() {
        if (size == 0)
            return -1;
        int rear = (front + size - 1) % arr.length;
        return arr[rear];
    }

    public void push(int x) {
        if (size == arr.length)
            return;
        int rear = (front + size) % arr.length;
        arr[rear] = x;
        size++;
    }

    public int poll() {
        if (size == 0)
            return -1;
        int res = arr[front];
        front = (front + 1) % arr.length;
        size--;
        return res;
    }

}

public class QueueImplement {

    
    public static void main(String[] args) {
        QueueLinked q = new QueueLinked();
        q.push(30);
        q.push(40);
        q.push(50);
        q.push(60);
        q.printQueue();
        q.poll();
        q.printQueue();
        System.out.println(q.peek());
        q.printQueue();
        System.out.println(q.poll());
        q.printQueue();

        System.out.println();

        QueueCirArray qc = new QueueCirArray(4);
        qc.push(30);
        qc.push(40);
        qc.push(50);
        qc.push(60);
        qc.printQueue();
        qc.poll();
        qc.push(70);
        System.out.println(qc.peek());
        qc.printQueue();
        System.out.println(qc.peek());
        qc.printQueue();
        System.out.println(qc.poll());
        qc.printQueue();

        System.out.println();

        QueueArr qa = new QueueArr(5);
        qa.push(20);
        System.out.println(qa.peek());
        System.out.println(qa.isEmpty());
        System.out.println(qa.poll());
        qa.printQueue();
        System.out.println(qa.isEmpty());

    }
}
