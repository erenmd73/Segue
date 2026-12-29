public class Song {
    private final String title;
    private final String artist;
    private final int durationSeconds;

    public Song(String title, String artist, int durationSeconds){
        this.title = title;
        this.artist = artist;
        this.durationSeconds = durationSeconds;
    }

    public String getTitle(){
        return this.title;
    }
    public String getArtist(){
        return this.artist;
    }
    public int getDurationSeconds(){
        return this.durationSeconds;
    }
    public String getFormattedDuration(){
        int minutes = durationSeconds / 60;
        int second = durationSeconds % 60;
        return String.format("%d:%02d", minutes, second);
    }

    @Override
    public String toString(){
        return title + " -" + " " + artist + " " + "(" + getFormattedDuration() + ")";
    }
}