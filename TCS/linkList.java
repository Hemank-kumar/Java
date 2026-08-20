package TCS;
import java.util.*;

class Node{
    int data;
    Node next;
     Node(int data){
         this.data=data;
     }
}

class myList{

    Node head;
    Node current;

    void insert(int data){
        Node newNode=new Node(data);

        if(head==null){
            head=newNode;
            current=head;
        }
        else{
            current.next=newNode;
            current=current.next;
        }

    }
    void print(){
        Node temp=head;

        while(temp!=null){
            System.out.print(temp.data+" ->");
            temp=temp.next;
        }
        System.out.println();
    }

}

public class linkList {
    public static void main(String[] args) {
        myList list=new myList();
        list.insert(10);
        list.insert(20);
        list.insert(30);

        list.print();
    }
}
