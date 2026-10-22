
import java.util.*;

class Song {
    String id;
    String title;
    String artist;

    Song(String id, String title, String artist) {
        this.id = id;
        this.title = title;
        this.artist = artist;
    }

    public String toString() {
        return title + " - " + artist;
    }
}

public class MediaPlayerQueue {
    LinkedList<Song> playlist = new LinkedList<>();
    LinkedList<Song> history = new LinkedList<>();

    // Add song at the end
    void addSong(Song s) {
        playlist.addLast(s);
        System.out.println("Added: " + s);
    }

    // Add priority song at the front
    void addPrioritySong(Song s) {
        playlist.addFirst(s);
        System.out.println("Priority song added: " + s);
    }

    // Insert song at a specific position
    void insertSong(int position, Song s) {
        if (position < 0 || position > playlist.size()) {
            System.out.println("Invalid position!");
            return;
        }

        playlist.add(position, s);
        System.out.println("Inserted: " + s);
    }

    // Remove duplicate songs using song ID
    void removeDuplicates() {
        HashSet<String> seen = new HashSet<>();
        Iterator<Song> it = playlist.iterator();

        while (it.hasNext()) {
            Song s = it.next();

            if (!seen.add(s.id)) {
                it.remove();
            }
        }

        System.out.println("Duplicate songs removed.");
    }

    // Play a song and maintain recent history
    void playSong(Song s) {
        history.removeIf(song -> song.id.equals(s.id));
        history.addFirst(s);

        if (history.size() > 10) {
            history.removeLast();
        }

        System.out.println("Now playing: " + s);
    }

    // Traverse forward using ListIterator
    void displayForward() {
        ListIterator<Song> it = playlist.listIterator();

        System.out.println("\nForward Playlist:");
        while (it.hasNext()) {
            System.out.println(it.next());
        }
    }

    // Traverse backward using ListIterator
    void displayBackward() {
        ListIterator<Song> it = playlist.listIterator(playlist.size());

        System.out.println("\nBackward Playlist:");
        while (it.hasPrevious()) {
            System.out.println(it.previous());
        }
    }

    // Display recent history
    void displayHistory() {
        System.out.println("\nRecent History:");
        for (Song s : history) {
            System.out.println(s);
        }
    }

    public static void main(String[] args) {
        MediaPlayerQueue player = new MediaPlayerQueue();

        Song s1 = new Song("1", "Shape of You", "Ed Sheeran");
        Song s2 = new Song("2", "Believer", "Imagine Dragons");
        Song s3 = new Song("3", "Perfect", "Ed Sheeran");
        Song s4 = new Song("2", "Believer", "Imagine Dragons");

        player.addSong(s1);
        player.addSong(s2);
        player.addSong(s3);
        player.addSong(s4);

        player.addPrioritySong(
                new Song("4", "Thunder", "Imagine Dragons"));

        player.insertSong(2,
                new Song("5", "Levitating", "Dua Lipa"));

        player.removeDuplicates();

        player.displayForward();
        player.displayBackward();

        player.playSong(s1);
        player.playSong(s2);
        player.playSong(s3);

        player.displayHistory();
    }
}
