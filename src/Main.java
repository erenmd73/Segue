public class Main {
    public static void main(String[] args) {
        Song song = new Song("Porcelain","Moby",242);
        Song song2 = new Song("Time","Pink Floyd",414);
        Node n1 = new Node(song);
        Node n2 = new Node(song2);
        n1.next = n2;
        n2.prev = n1;

        System.out.println(song);
        System.out.println(song2);

        System.out.println(n2.prev.data);
        System.out.println(n1.next.data);
       
    }
}
