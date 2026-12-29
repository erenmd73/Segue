public class Main {
    public static void main(String[] args) {
        Song song = new Song("Porcelain","Moby",242);
        Song song2 = new Song("Time","Pink Floyd",414);
        Song song3 = new Song("Delilah(pull me out of this)", "Fred Again", 251);
        
        Playlist playlist = new Playlist();
        playlist.printAll();

        playlist.addLast(song);
        playlist.addLast(song2);
        playlist.addLast(song3);
       
        playlist.printAll();
        System.out.println();
        playlist.printReverse();
    }
}
