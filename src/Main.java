import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;
import java.util.concurrent.ScheduledFuture;

public class Main {
    public static ArrayList<Song> bubbleSort(ArrayList<Song> songs){
        Song temp;
        for (int i = 0; i < songs.size()-1 ; i++) {
            for (int j = 0; j < songs.size()-1-i; j++){
                if (songs.get(j).getName().compareTo(songs.get(j+1).getName()) > 0){
                    temp = songs.get(j);
                    songs.set(j, songs.get(j+1));
                    songs.set(j+1, temp);
                }
            }
        }

        return songs;
    }

    public static String binarySearch(ArrayList<Song> songs, String key){
        int low = 0, mid = 0, high = songs.size()-1;
        boolean found = false;

        while ((low <= high) && !found){
            mid = (low + high) / 2;

            if(songs.get(mid).getName().equals(key)){
                found = true;
            } else if (songs.get(mid).getName().compareTo(key) < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        if (found) {
            return songs.get(mid).getName();
        } else {
            return "Was not found";
        }
    }


    public static void main(String[] args) {
        Song song1 = new Song("Teletubbies soundtrack", "Dipsy", "Season 1", 2, "Kids songs");
        Song song2 = new Song("Nude", "Radiohead", "In Rainbows", 4, "Alternative rock");
        Song song3 = new Song("India Rubber", "Radiohead", "Pablo Honey (B-side)", 3, "Alternative rock");
        Song song4 = new Song("Creep", "Radiohead", "Pablo Honey", 4, "Alternative rock");
        Song song5 = new Song("2 + 2 = 5", "Radiohead", "Hail to the Thief", 4, "Alternative rock");
        Song song6 = new Song("Jigsaw Falling Into Place", "Radiohead", "In Rainbows", 4, "Alternative rock");
        Song song7 = new Song("No Surprises", "Radiohead", "OK Computer", 4, "Alternative rock");
        Song song8 = new Song("Karma Police", "Radiohead", "OK Computer", 4, "Alternative rock");
        Song song9 = new Song("Paranoid Android", "Radiohead", "OK Computer", 6, "Alternative rock");
        Song song10 = new Song("Street Spirit (Fade Out)", "Radiohead", "The Bends", 4, "Alternative rock");

        ArrayList<Song> songs = new ArrayList<>();
        songs.add(song1);
        songs.add(song2);
        songs.add(song3);
        songs.add(song4);
        songs.add(song5);
        songs.add(song6);
        songs.add(song7);
        songs.add(song8);
        songs.add(song9);
        songs.add(song10);

        ArrayList<Song> sortedSongs = bubbleSort(songs);

        //prints out song names
        for (Song song: sortedSongs){
            System.out.println(song.getName());
        }

        // UI for song search
        System.out.println();
        Scanner input = new Scanner(System.in);
        System.out.println("What song do you want to search for?");
        String wantedSong = input.nextLine();

        System.out.println("Found " + binarySearch(songs, wantedSong));
    }
}