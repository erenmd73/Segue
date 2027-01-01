import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PlaylistTest {

    @Test
    void playNextMovesToNextSong() {
        Song porcelain = new Song("Porcelain", "Moby", 242);
        Song time = new Song("Time", "Pink Floyd", 414);
        Playlist playlist = new Playlist();
        playlist.addLast(porcelain);
        playlist.addLast(time);

        playlist.playNext();

        assertEquals(time, playlist.getCurrentSong());
    }

    @Test
    void playNextOnLastSongGoesToFirst() {
        Song first = new Song("First", "Artist", 100);
        Song second = new Song("Second", "Artist", 200);
        Playlist playlist = new Playlist();
        playlist.addLast(first);
        playlist.addLast(second);

        playlist.playNext();
        playlist.playNext();

        assertEquals(first, playlist.getCurrentSong());
    }

    @Test 
    void emptyPlaylistHasNoCurrentSong() {
        Playlist playlist = new Playlist();
        
        playlist.playNext();

        assertNull(playlist.getCurrentSong());
    }
}
