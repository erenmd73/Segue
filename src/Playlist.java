public class Playlist {
    private Node head; 
    private Node tail;
    private int size;

    public void addLast(Song song){
        Node newNode = new Node(song);
        if(head == null){
            head = newNode;
            tail = newNode;
        }else{
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        } 
        size++;
    }
    public void printAll(){
        int count = 1;
        Node iterator = head;  
        while(iterator != null){
            System.out.println(count + ". " + iterator.data);
            count++;
            iterator = iterator.next;
        }    
    }
    public void printReverse(){
        int count = size;
        Node iterator = tail;
        while(iterator != null){
            System.out.println(count + ". " + iterator.data);
            count--;
            iterator = iterator.prev;
        } 
    }
}
