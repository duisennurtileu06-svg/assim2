
public class LabTests {

    private static int passed = 0;
    private static int failed = 0;

    public static void check(String testName, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + testName);
        } else {
            failed++;
            System.out.println("[FAIL] " + testName);
        }
    }

    public static void main(String[] args) {

        // ARTIST TESTS
        System.out.println("========== ARTIST TESTS ==========");

        Artist artist = new Artist("Drake", "rap", 2006);

        check("Normal artist name",
                artist.getName().equals("Drake"));

        check("Normal artist genre",
                artist.getGenre().equals("rap"));

        check("Artist active in 2020",
                artist.isActiveIn(2020));

        check("Boundary debut year 1900",
                new Artist("Test", "pop", 1900)
                        .getDebutYear() == 1900);

        check("Boundary debut year 2026",
                new Artist("Test", "pop", 2026)
                        .getDebutYear() == 2026);

        check("Invalid artist name",
                new Artist(null, "pop", 2000)
                        .getName().equals("Unknown artist"));

        check("Invalid artist genre",
                new Artist("Test", " ", 2000)
                        .getGenre().equals("other"));

        check("Invalid debut year",
                new Artist("Test", "pop", 1800)
                        .getDebutYear() == 0);


        // SONG TESTS
        System.out.println("\n========== SONG TESTS ==========");

        Song song = new Song("Test Song", artist, 185);

        song.play();

        check("Play increases plays",
                song.getPlays() == 1);

        check("Like works after play",
                song.like());

        check("Like count increases",
                song.getLikes() == 1);

        check("Cannot like twice without playing",
                !song.like());

        check("Like rate calculation",
                song.likeRate() == 1.0);

        check("Normal duration",
                song.duration().equals("3:05"));

        check("Boundary duration 1 second",
                new Song("Short", artist, 1)
                        .duration().equals("0:01"));

        check("Boundary duration 3600 seconds",
                new Song("Long", artist, 3600)
                        .duration().equals("60:00"));

        check("Invalid song title",
                new Song(null, artist, 100)
                        .getTitle().equals("Untitled"));

        check("Invalid duration",
                new Song("Invalid", artist, 0)
                        .getSeconds() == 0);

        check("Null artist",
                new Song("Test", null, 100)
                        .getArtist().getName()
                        .equals("Unknown artist"));


        // PLAYLIST TESTS
        System.out.println("\n========== PLAYLIST TESTS ==========");

        Playlist playlist = new Playlist("Test Playlist", 3);

        Song song1 = new Song("Song 1", artist, 100);
        Song song2 = new Song("Song 2", artist, 200);
        Song song3 = new Song("Song 3", artist, 300);

        check("Add song",
                playlist.add(song1));

        check("Get song",
                playlist.get(0) == song1);

        check("Reject duplicate song",
                !playlist.add(song1));

        playlist.add(song2);
        playlist.add(song3);

        check("Reject song when full",
                !playlist.add(new Song("Extra", artist, 100)));

        check("Invalid get index",
                playlist.get(-1) == null);

        check("Total seconds",
                playlist.totalSeconds() == 600);

        check("Move song up",
                playlist.moveUp(2)
                        && playlist.get(1) == song3);

        check("Cannot move first song up",
                !playlist.moveUp(0));

        song1.play();
        song2.play();
        song2.play();

        check("Most played song",
                playlist.mostPlayed() == song2);

        check("getSongs returns a separate array",
                playlist.getSongs() != playlist.getSongs());

        Song[] copy = playlist.getSongs();
        copy[0] = null;

        check("Changing copy does not change playlist",
                playlist.get(0) != null);

        check("Remove song",
                playlist.remove(0) == song1);

        check("Empty playlist mostPlayed",
                new Playlist("Empty", 5).mostPlayed() == null);

        check("Capacity below 1 becomes 1",
                new Playlist("Small", 0).getCapacity() == 1);

        check("Capacity above 100 becomes 100",
                new Playlist("Large", 150).getCapacity() == 100);


        // FINAL RESULTS
        System.out.println("\n========== FINAL RESULTS ==========");

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);

        if (failed == 0) {
            System.out.println("ALL TESTS PASSED!");
        } else {
            System.out.println("SOME TESTS FAILED!");
        }
    }
}
