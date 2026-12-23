public class Main {
    public static void main(String[] args) {
        Artist firstArtist = new Artist("Aru Nova", "pop", 2018);
        Artist secondArtist = new Artist("Steppe Echo", "indie", 2021);
        Song shared = new Song("Bauyrzhan", firstArtist, 185);
        Song second = new Song("City Lights", firstArtist, 212);
        Song third = new Song("Morning Road", secondArtist, 196);
        Song fourth = new Song("Quiet Sky", secondArtist, 243);

        Artist invalidArtist = new Artist(" ", null, 1800);
        Song invalidSong = new Song(null, null, -5);
        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);

        Playlist morning = new Playlist("Morning", 5);
        Playlist evening = new Playlist("Evening", 5);
        morning.add(shared);
        morning.add(second);
        morning.add(third);
        evening.add(fourth);
        evening.add(shared);

        morning.playAll();
        evening.playAll();
        morning.playAll();
        shared.like();
        shared.like();
        second.like();

        System.out.println("\nBefore reordering:");
        morning.printReport();
        System.out.println("\nShared song plays in Morning: " + morning.get(0).getPlays());
        System.out.println("Shared song plays in Evening: " + evening.get(1).getPlays());
        System.out.println("Same object: " + (morning.get(0) == evening.get(1)));

        System.out.println("\nMove third song up: " + morning.moveUp(2));
        System.out.println("Removed: " + morning.remove(1));
        System.out.println("Most played: " + morning.mostPlayed());

        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("Playlist unchanged after editing copy: " + (morning.get(0) == shared));
        System.out.println("\nFinal playlists:");
        morning.printReport();
        evening.printReport();
    }
}
