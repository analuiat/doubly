public class DoublyLinkedList {
    Node head;
    Node tail;
    int tamanho = 0;

    public void addNodeByTail(int data){
        Node newNode = new Node(data);

        if(head == null){head = tail =  newNode;return;}

        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;

        tamanho++;

    }


    public void addNodeByHead(int data){
        Node newNode = new Node(data);

        if(head == null){head = tail =  newNode;return;}

        head.prev = newNode;
        newNode.next = head;
        head = newNode;

        tamanho++;

    }




    public void printAll(){
        Node temp = head;
        System.out.println("----------------------------------------------");
        while(temp != null){
            String prevData = (temp.prev != null) ? String.valueOf(temp.prev.data) : "null";
            String nextData = (temp.next != null) ? String.valueOf(temp.next.data) : "null";
    
            System.out.println("Prev: " + prevData);
            System.out.println("Atual: " + temp.data);
            System.out.println("Next: " + nextData);
            System.out.println("Tamanho: " + tamanho);
            System.out.println("----------------------------------------------");
            
            temp = temp.next;
        }
        System.out.println("Head:" + head.data + "\nTail:" + tail.data);
    }

    int contador = 0;
    public void printByPosition(int position){
        Node curr = head;

        if(position > tamanho || position < 0){System.out.println("Nem existe essa posição mano...");}

        while(curr != null){
            if (contador == position) {
                System.out.println(curr.data);
                return;
            }
            contador++;
            curr = curr.next;
        }
    }


}