import java.util.Scanner;

public class MusicLibrary{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Playlist myPlaylist = new Playlist("My favourites");

        Artist artist1 = new Artist("Eminem", " Rap");
        Artist artist2 = new Artist("Pink Floyd", "Rock");

        myPlaylist.addSong(new Song("Lose Yourself", artist1, 350));
        myPlaylist.addSong(new Song("Bike", artist2, 207));
        myPlaylist.addSong(new Song("The Real Slim Shady", artist1, 288));

        System.out.println("Welcome to Music Library");

        while (true){
            System.out.println("\n1. View Playlist\n2. Sort by Title\n3. Search by Title\n4. Filter by Genre\n5. Exit");
            System.out.println("Choose an option:");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if(choice == 1){
                myPlaylist.displayPlaylist();
            }
            else if(choice == 2){
                myPlaylist.sortByTitle();
                myPlaylist.displayPlaylist();
            }
            else if(choice == 3){
                System.out.println("Enter song title:");
                String title = scanner.nextLine();
                myPlaylist.searchByTitle(title);
            }
            else if(choice == 4){
                System.out.println("Enter genre");
                String genre = scanner.nextLine();
                myPlaylist.filterByGenre(genre);
            }
            else if(choice == 5){
                System.out.println("Goodbye");
                break;
            }
        }
        scanner.close();
    }
}
