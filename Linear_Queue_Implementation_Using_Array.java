package dsa;

import java.util.Scanner;

class Queue{
    int front;
    int rear;
    int [] queue;
    int size;

    Queue(int size){
        this.size=size;
        queue=new int[size];
        front=-1;
        rear=0;
    }

    void enQueue(int data){
        if(rear==size){
            System.out.println("-----------------------------queue is Full-------------------------------------");
        }
        else{
            if(front==-1 && rear==0){
                System.out.println("before enqueue front :"+front);
                front++;
                System.out.println("after enqueue front :"+front);
                System.out.println("before enqueue rear :"+rear);
                queue[rear]=data;
                rear++;
                System.out.println("after enqueue rear :"+rear);

            }
            else{
                System.out.println("before enqueue rear :"+rear);
                queue[rear]=data;
                rear++;
                System.out.println("after enqueue rear :"+rear);
                System.out.println("-------------------------Data Enqueued Sucessfully--------------------------");
            }

        }
    }



    void deQueue(){
        if(front>rear|| front==-1){
            System.out.println("-------------------------------Queue is Empty!!!!!!!---------------------------");
        }
        else{
            System.out.println("before deleting ,front :"+front);
            System.out.println(queue[front]);
            front++;
            System.out.println("Afer deleting , front :"+front);
        }

    }

    void peek(){
        System.out.println("----------------------------------"+queue[front]+"--------------------------------------");
    }
    boolean isEmpty(){
        if(front >rear || (front==-1 && rear==0)){
            return true;
        }
        return false;
    }


    void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
        } else {
            System.out.print("Queue Elements: ");
            for (int i = front; i <= rear-1; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }

}

public class Linear_Queue_Implementation_Using_Array {
    public static void main(String[] args) {
        System.out.print("enter the size of queue:");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        Queue newQueue=new Queue(a);
        int e=0;
        while(e!=5) {
            System.out.println("------------------------select choice--------------\n1)Dequeue\n2)Enqueue\n3)peek\n4)isEmpty 5)Display\n6)exit");
            int chs=sc.nextInt();
            switch (chs){
                case 1:newQueue.deQueue();break;
                case 2:
                    System.out.println("Enter data to add:");
                    int data=sc.nextInt();
                    newQueue.enQueue(data);break;
                case 4: newQueue.isEmpty();break;
                case 3: newQueue.peek();break;
                case 6:e=5;break;
                case 5:newQueue.display(); break;
                default:
                    System.out.println("Invalid Choice :::!!!");
            }
        }
    }
}
