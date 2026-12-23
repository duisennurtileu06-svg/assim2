
public class Main {

    public static void main(String[] args) {

        // Create artists
        Artist artist1 = new Artist("The Weeknd", "pop", 2010);
        Artist artist2 = new Artist("Eminem", "rap", 1996);
        Artist invalidArtist = new Artist(null, null, 0);

        // Create songs
        Song song1 = new Song("Nurtileu Duisen", artist1, 210);
        Song song2 = new Song("Blinding Lights", artist1, 200);
        Song song3 = new Song("Lose Yourself", artist2, 326);
        Song song4 = new Song("Mockingbird", artist2, 250);

        // Invalid song
        Song invalidSong = new Song(null, null, -1);

        // Print artists
        System.out.println("========== ARTISTS ==========");
        System.out.println(artist1);
        System.out.println(artist2);
        System.out.println(invalidArtist);

        // Print songs
        System.out.println("\n========== SONGS ==========");
        System.out.println(song1);
        System.out.println(song2);
        System.out.println(song3);
        System.out.println(song4);
        System.out.println(invalidSong);

        // Create playlists
        Playlist playlist1 = new Playlist("My Favorites", 10);
        Playlist playlist2 = new Playlist("Best Songs", 10);

        // Add songs
        playlist1.add(song1);
        playlist1.add(song2);
        playlist1.add(song3);
        playlist1.add(song4);

        playlist2.add(song1);
        playlist2.add(song3);

        // Play all songs at least 3 times
        playlist1.playAll();
        playlist1.playAll();
        playlist1.playAll();

        playlist2.playAll();
        playlist2.playAll();
        playlist2.playAll();

        // Like songs
        song1.like();
        song1.like();
        song2.like();
        song3.like();

        // Demonstrate shared song object
        System.out.println("\n========== SHARED SONG ==========");

        System.out.println("Playlist 1 plays: "
                + playlist1.get(0).getPlays());

        System.out.println("Playlist 2 plays: "
                + playlist2.get(0).getPlays());

        System.out.println("Same song object: "
                + (playlist1.get(0) == playlist2.get(0)));

        // Demonstrate moveUp
        System.out.println("\n========== MOVE UP ==========");
        playlist1.moveUp(2);
        playlist1.printReport();

        // Demonstrate remove
        System.out.println("\n========== REMOVE ==========");
        Song removed = playlist1.remove(3);
        System.out.println("Removed: " + removed);

        // Demonstrate mostPlayed
        System.out.println("\n========== MOST PLAYED ==========");
        System.out.println(playlist1.mostPlayed());

        // Demonstrate getSongs copy
        System.out.println("\n========== ARRAY COPY ==========");

        Song[] copy = playlist1.getSongs();
        copy[0] = null;

        System.out.println("Original unchanged: "
                + (playlist1.get(0) != null));

        // Print reports
        System.out.println("\n========== PLAYLIST 1 ==========");
        playlist1.printReport();

        System.out.println("\n========== PLAYLIST 2 ==========");
        playlist2.printReport();
    }
}
