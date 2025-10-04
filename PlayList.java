import java.util.Scanner;

public class PlayList {
    private static MyDoubleLinkedList<Song> songs = new MyDoubleLinkedList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("*** Playlist Manager! ***");
        System.out.println("Commands:");
        System.out.println("add\nremove\ncount\nplay\nquit\n");

        while (true) {
            System.out.print(": ");
            String command = scanner.nextLine().trim().toLowerCase();

            switch (command) {
                case "add":
                    System.out.print("Enter artist: ");
                    String artist = scanner.nextLine();
                    System.out.print("Enter title: ");
                    String title = scanner.nextLine();
                    songs.add(new Song(artist, title));
                    break;

                case "remove":
                    System.out.print("Enter title to remove: ");
                    String removeTitle = scanner.nextLine();
                    boolean removed = songs.remove(new Song("", removeTitle));
                    if (!removed) {
                        System.out.println("Song not found!");
                    }
                    break;

                case "count":
                    System.out.println("Total songs: " + songs.size());
                    break;

                case "play":
                    System.out.println("Playlist:");
                    songs.printList();
                    break;

                case "quit":
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Unknown command!");
            }
        }
    }
}
