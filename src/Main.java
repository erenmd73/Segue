public class Main {
    public static void main(String[] args) {
        Song song = new Song("Porcelain","Moby",242);
        Song song2 = new Song("Time","Pink Floyd",414);
        Song song3 = new Song("Delilah(pull me out of this)", "Fred Again", 251);
        Playlist empty = new Playlist();
        Playlist playlist = new Playlist();


        playlist.printAll();


        playlist.addLast(song);
        playlist.addLast(song2);
        playlist.addLast(song3);
       
        playlist.printAll();
        System.out.println();
        playlist.printReverse();
        empty.playNext();
        empty.playPrevious();
        System.out.println(empty.getCurrentSong());

        System.out.println(playlist.getCurrentSong());   
        playlist.playNext();
        System.out.println(playlist.getCurrentSong());   
        playlist.playNext();
        System.out.println(playlist.getCurrentSong());   
        playlist.playNext();
        System.out.println(playlist.getCurrentSong());   
        playlist.playPrevious();
        System.out.println(playlist.getCurrentSong());   
        playlist.playPrevious();
        System.out.println(playlist.getCurrentSong());
        playlist.playPrevious();
        System.out.println(playlist.getCurrentSong());   
    }       
}
