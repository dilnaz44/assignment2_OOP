
public class Main {

    public static void main(String[] args) {
        Artist artist1 = new Artist("Ariana Grande", "pop", 2013);
        Artist artist2 = new Artist("Seventeen", "k-pop", 2015);

        Song song1 = new Song("Dilnaz", artist1, 185);
        Song song2 = new Song("Love me harder", artist1, 235);
        Song song3 = new Song("IDUBILU", artist2, 209);
        Song song4 = new Song("past life", artist2, 215);

        Artist invalidArtist = new Artist("   ", null, 1800);
        Song invalidSong = new Song("", null, -10);

        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);

        Playlist playlist1 = new Playlist("Favorites", 10);
        Playlist playlist2 = new Playlist("Roadtrip", 5);

        playlist1.add(song1);
        playlist1.add(song2);
        playlist1.add(song3);
        playlist2.add(song3);
        playlist2.add(song4);
        playlist1.playAll();
        playlist1.playAll();
        playlist2.playAll();
        song1.like();
        song1.like();
        song3.like();
        song4.like();

        boolean result = song1.like();

        System.out.println("Can like again: " + result);
        System.out.println("--- Playlist 1 ---");
        playlist1.printReport();
        System.out.println("--- Playlist 2 ---");
        playlist2.printReport();

        System.out.println("--- Shared Song ---");

        System.out.println("Plays in playlist 1: "
                + playlist1.get(2).getPlays());
        System.out.println("Plays in playlist 2: "
                + playlist2.get(0).getPlays());
        System.out.println("--- Move Up ---");

        playlist1.moveUp(2);
        playlist1.printReport();

        System.out.println("--- Most Played ---");
        Song popularSong = playlist1.mostPlayed();
        System.out.println(popularSong);

        System.out.println("--- Remove Song ---");
        Song removedSong = playlist2.remove(1);
        System.out.println("Removed song: " + removedSong);

        playlist2.printReport();
        System.out.println("--- Copy Test ---");
        Song[] copiedSongs = playlist1.getSongs();
        copiedSongs[0] = null;

        if (playlist1.get(0) != null) {
            System.out.println("Original playlist is unchanged!");
        } else {
            System.out.println("Original playlist was changed!");
        }
    }
}
