public class LabTest {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }
    public static void main(String[] args) {
        Artist a = new Artist("Drake", "rap", 2018);
        Song s = new Song("Dilnaz", a, 185);
        check("Artist valid fields", a.getName().equals("Drake") && a.isActiveIn(2026));
        check("Song duration format", s.duration().equals("3:05"));
        s.play();
        check("Like once per play", s.like() && !s.like() && s.likeRate() == 1.0);

        Artist edgeArtist = new Artist("Taylor Swift", "pop", 1900);
        Playlist tiny = new Playlist("Lover", 0);
        tiny.add(s);
        check("Artist debutYear lower bound", edgeArtist.getDebutYear() == 1900);
        check("Playlist capacity clamped to 1", tiny.getCapacity() == 1 && !tiny.add(s));
        check("Playlist moveUp on index 0 is false", !tiny.moveUp(0));

        Artist badArtist = new Artist(null, " ", 3000);
        Song badSong = new Song("", null, 5000);
        check("Invalid artist defaults", badArtist.getName().equals("Unknown artist")
                && badArtist.getGenre().equals("other") && badArtist.getDebutYear() == 0);
        check("Invalid song defaults", badSong.getTitle().equals("Untitled")
                && badSong.getSeconds() == 0 && badSong.duration().equals("-:--"));
        check("Playlist remove out of bounds", tiny.remove(5) == null);

        Song[] snapshot = tiny.getSongs();
        snapshot[0] = null;
        check("getSongs returns a copy", tiny.get(0) == s);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
