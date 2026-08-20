    package TCS;

    class DLLNode{
        int data;
        DLLNode next;
        DLLNode prev;
        DLLNode(int data){
            this.data = data;
        }

        class meth{

            DLLNode head;
            DLLNode current;

            void insert(int data){
                DLLNode newNode = new DLLNode(data);
                if(head == null){
                    head = newNode;
                    current = head;
                    prev = null;
                }else{
                    current.next = newNode;
                    current = current.next;
                }
            }

            void print(){
                if(head == null)return;

                DLLNode temp = head;

                while(temp != null){
                    System.out.print(temp.data);
                    if(temp.next != null){
                        System.out.print(" -->");
                    }
                    temp = temp.next;
                }
            }


        }
    }

    public class DLL {
    }
