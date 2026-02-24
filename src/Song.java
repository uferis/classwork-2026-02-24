public class Song {
    private String name;
    private String artist;
    private String album;
    private int length;
    private String genre;

    public Song(String name, String artist, String album, int length, String genre){
        this.name =  name;
        this.artist = artist;
        this.album = album;
        this.length = length;
        this.genre = genre;
    }


    //getter
    public String getName(){
        return name;
    }

    public String getArtist() {
        return artist;
    }

    public String getAlbum() {
        return album;
    }

    public int getLength() {
        return length;
    }

    public String getGenre() {
        return genre;
    }

}
