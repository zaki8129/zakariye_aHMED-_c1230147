import java.util.Scanner;
public class CircularArray {
    public static void main(String[] args) {
        try{
            Scanner input = new  Scanner(System.in);
            System.out.println("Enter the Array Capacity");
            int size = input.nextInt();
            CircularArray test=new CircularArray(size);


            for (int i = 0; i < size; i++) {
                System.out.println("Enter value");
                int element=input.nextInt();
                test.enqueue(element);


            }

            System.out.println("queue Elements");

            test.display();
            System.out.println("dequed Element: "+test.dequeue());

            System.out.println("Enter element to search: ");
            int search=input.nextInt();
            test.search(search);




        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    int [] queue;
    int front,rear,maxsize,counter;
    CircularArray(int size){
        maxsize=size;
        front=rear-1;
        counter=0;
        queue=new int[maxsize];
    }
    //    add-enqueue
    void enqueue(int data) throws Exception {

        if (isfull()) {
            throw new Exception("Array is full");
        }

        // Check duplicate FIRST
        for (int i = 0; i < counter; i++) {
            if (queue[i] == data) {
                throw new Exception("Duplicate not allowed");
            }
        }

        // Insert element
        if (isempty()) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % maxsize;
        }

        queue[rear] = data;
        counter++;
    }



    //    dequeue
    int dequeue()throws Exception{
        if (isempty()){
            throw new Exception("queue is empty");
        }
        int remove=queue[front];
        front=(front+1)%maxsize;
        counter--;
        return remove;
    }

    //    searching
    int search(int element) {
        if (isempty()) {
            System.out.println("Queue is empty");

        }


        int index = front;

        for (int i = 0; i < counter; i++) {
            if (queue[index]==element) {
                System.out.println(element + " found at index " + index);
                return index;
            }
            index = (index + 1) % maxsize;
        }


        return -1;
    }
    //    display
    void display()throws Exception{
        if (isempty()){
            throw new Exception("queue is empty");
        }
        int index=front;
        for (int i=0; i<counter;i++){
            System.out.println(queue[index]);
            index=(index+1)%maxsize;
        }
        System.out.println();
    }
    //    isempty
    boolean isempty(){
        return counter==0;
    }
    //    isfull
    boolean isfull(){
        return counter==maxsize;
    }
    //    size
    int size(){
        return counter;
    }
}
