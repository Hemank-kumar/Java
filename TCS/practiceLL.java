package TCS;

class Node2{
    int data;
    Node2 next;
    Node2(int data){
        this.data = data;
    }
}

class meth{
    Node2 head;
    Node2 current;

    void insert(int data){
        Node2 newNode = new Node2(data);
        if(head == null){
            head = newNode;
            current = head;
        }else{
            current.next = newNode;
            current = current.next;

        }
    }

    void print(){

        if(head == null){
            return;

        }

        Node2 temp = head;
        while(temp != null){
            System.out.print(temp.data);
            if(temp.next != null){
                System.out.print(" -->");
            }
            temp = temp.next;
        }
    }

}

public class practiceLL {
    public static void main(String[] args) {


    }
}
