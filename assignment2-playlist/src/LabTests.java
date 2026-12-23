public class LabTests {
    private static int passed;
    private static int failed;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Artist artist = new Artist("Aru Nova", "pop", 2018);
        check("artist fields", artist.getName().equals("Aru Nova")
                && artist.getGenre().equals("pop") && artist.getDebutYear() == 2018);
        check("artist active after debut", artist.isActiveIn(2020) && !artist.isActiveIn(2017));
        Song song = new Song("Morning", artist, 185);
        check("song fields", song.getTitle().equals("Morning") && song.getArtist() == artist
                && song.getSeconds() == 185);
        check("duration formatting", song.duration().equals("3:05"));
        check("no likes before a play", !song.like() && song.likeRate() == 0.0);
        song.play();
        song.play();
        check("like after play", song.like() && song.getLikes() == 1 && song.likeRate() == 0.5);
        check("one like per play", song.like() && !song.like() && song.getLikes() == 2);

        Playlist playlist = new Playlist("Mix", 3);
        Song second = new Song("Night", artist, 60);
        Song third = new Song("Road", artist, 120);
        check("add first song", playlist.add(song));
        check("duplicate object rejected", !playlist.add(song));
        check("add remaining songs", playlist.add(second) && playlist.add(third));
        check("total seconds", playlist.totalSeconds() == 365);
        check("most played", playlist.mostPlayed() == song);
        check("move up", playlist.moveUp(2) && playlist.get(1) == third);
        check("remove shifts songs", playlist.remove(0) == song && playlist.get(0) == third
                && playlist.get(1) == second && playlist.getCount() == 2);
        Song[] copy = playlist.getSongs();
        copy[0] = null;
        check("getSongs returns a copy", playlist.get(0) == third && playlist.getSongs() != copy);
        Playlist other = new Playlist("Other", 2);
        other.add(second);
        playlist.playAll();
        other.playAll();
        check("shared song keeps plays", playlist.get(1) == other.get(0) && second.getPlays() == 2);

        // Boundary cases
        check("first song cannot move up", !playlist.moveUp(0));
        check("empty playlist", new Playlist("Empty", 1).mostPlayed() == null);
        Artist earliest = new Artist("A", "pop", 1900);
        Artist latest = new Artist("B", "pop", 2026);
        check("debut year boundaries", earliest.isActiveIn(1900) && latest.isActiveIn(2026));
        check("length boundaries", new Song("Short", artist, 1).duration().equals("0:01")
                && new Song("Long", artist, 3600).duration().equals("60:00"));
        Playlist small = new Playlist("Small", 1);
        check("full playlist rejects add", small.add(song) && !small.add(second));
        check("capacity boundaries", new Playlist("Min", 0).getCapacity() == 1
                && new Playlist("Max", 101).getCapacity() == 100);

        // Invalid cases
        Artist unknown = new Artist(null, " ", 1899);
        check("unknown artist", unknown.getName().equals("Unknown artist")
                && unknown.getGenre().equals("other") && unknown.getDebutYear() == 0
                && !unknown.isActiveIn(2026));
        Song invalid = new Song(" ", null, 3601);
        check("unknown song", invalid.getTitle().equals("Untitled")
                && invalid.getArtist().getName().equals("Unknown artist")
                && invalid.getSeconds() == 0 && invalid.duration().equals("-:--"));
        check("invalid playlist inputs", !playlist.add(null) && playlist.get(-1) == null
                && playlist.remove(99) == null && !playlist.moveUp(99));
        check("unknown playlist name", new Playlist(null, 2).getName().equals("New playlist"));
        System.out.println("Passed: " + passed + " | Failed: " + failed);
    }
}
