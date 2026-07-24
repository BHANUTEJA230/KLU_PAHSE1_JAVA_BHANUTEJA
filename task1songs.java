import java.util.Scanner;

class Node {
    int songId;
    Node next;

    Node(int songId) {
        this.songId = songId;
        this.next = null;
    }
}

public class Main {

    Node head = null;
    Node tail = null;

    // Add song to circular linked list
    public void addSong(int songId) {
        Node newNode = new Node(songId);

        if (head == null) {
            head = newNode;
            tail = newNode;
            tail.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
    }

    // Play K songs
    public void playSongs(int k) {
        if (head == null) {
            System.out.println("Playlist is empty.");
            return;
        }

        Node temp = head;

        System.out.println("Playing Playlist:");
        for (int i = 0; i < k; i++) {
            System.out.print(temp.songId);
            if (i < k - 1) {
                System.out.print(" -> ");
            }
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Main playlist = new Main();

        System.out.print("Enter number of songs: ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume newline

        System.out.print("Enter song IDs: ");
        String input = sc.nextLine();

        String[] songs = input.split(",");

        for (int i = 0; i < n; i++) {
            playlist.addSong(Integer.parseInt(songs[i].trim()));
        }

        System.out.print("Enter number of songs to play (K): ");
        int k = sc.nextInt();

        playlist.playSongs(k);

        sc.close();
    }
}
