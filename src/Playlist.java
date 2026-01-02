import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Playlist {
    private String playlistName;
    private List<Song> songs;

    public Playlist(String playlistName){
        this.playlistName = playlistName;
        this.songs = new ArrayList<>();
    }

    public void addSong(Song song){
        songs.add(song);
    }

    public void searchByTitle(String title){
        System.out.println("\nSearching for:" + title);
        for(Song s: songs){
            if(s.getTitle().equalsIgnoreCase(title)){
                System.out.println("Found:" + s);
                return;
            }
        }
        System.out.println("Songs not found");
    }

    public void filterByGenre(String genre){
        System.out.println("\nFiltering by genre:" + genre);
        for(Song s: songs){
            if(s.getArtist().getGenre().equalsIgnoreCase(genre)){
                System.out.println(s);
            }
        }
    }

    public void sortByTitle(){
        songs.sort(Comparator.comparing(LibraryItem::getTitle));
        System.out.println("\nPlaylist sorted by title");
    }

    public void displayPlaylist(){
        System.out.println("\n---" + playlistName + "---");
        for(Song s: songs){
            System.out.println(s);
        }
    }
}
