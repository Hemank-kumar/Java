package TCS;

import java.util.*;

public class LL {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        LL list = new LL();
        list.insertLast(1);
        list.insertLast(2);
        list.insertLast(3);
        list.insertLast(4);
        list.insertLast(5);
        list.insertFront(0);

        list.deleteByValue(5);

        list.size();

        list.display();
    }

    Node1 head;
    private int size;

    public LL(){
        head = null;
        size = 0;
    }

    public void size(){
        System.out.println("Size: " + size);
    }

    public void insertLast(int data){
        Node1 newNode1 = new Node1(data);
        if(head == null){
            head =newNode1;
            size++;
            return;
        }
        Node1 current = head;
        while(current.next != null){
            current = current.next;
        }
        current.next = newNode1;
        size++;
    }

    public void insertFront(int data){
        Node1 newNode1 = new Node1(data);
        newNode1.next = head;
        head = newNode1;
        size++;
    }

    public void insertAtPosition(int pos){
        Node1 newNode1 = new Node1(pos);

    }

    public void display(){
        Node1 temp = head;
        while(temp != null){
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.print("END");
    }

    public void deleteByValue(int data){


        if(head.val == data){
            head = head.next;
            size--;
            return;
        }

        Node1 temp = head;
        while(temp.next != null && temp.next.val != data){
            temp = temp.next;
        }

        if(temp.next != null){
            temp.next = temp.next.next;
            size--;
        }
    }

}

class Node1{
    int val;
    Node1 next;

    Node1(int data){
        this.val = data;
        this.next = null;
    }
}
