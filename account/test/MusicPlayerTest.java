import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MusicPlayerTest {
    private MusicPlayer playerWithSongs() {
        MusicPlayer player = new MusicPlayer();
        player.turnOn();
        player.addSong("Song A");
        player.addSong("Song B");
        player.addSong("Song C");
        return player;
    }

    @Test
    public void testThatPlayerCanBeTurnedOn() {
        MusicPlayer player = new MusicPlayer();
        player.turnOn();
        Assertions.assertTrue(player.isOn());
    }

    @Test
    public void testThatPlayerCanBeTurnedOff() {
        MusicPlayer player = new MusicPlayer();
        player.turnOn();
        player.turnOff();
        Assertions.assertFalse(player.isOn());
    }

    @Test
    public void testThatTurningOffStopsPlayback() {
        MusicPlayer player = playerWithSongs();
        player.play();
        player.turnOff();
        Assertions.assertFalse(player.isPlaying());
    }

    @Test
    public void testThatSongCanBeAdded() {
        MusicPlayer player = new MusicPlayer();
        player.addSong("Song A");
        Assertions.assertEquals(1, player.getSongCount());
    }

    @Test
    public void testThatPlayStartsPlayback() {
        MusicPlayer player = playerWithSongs();
        player.play();
        Assertions.assertTrue(player.isPlaying());
    }

    @Test
    public void testThatCannotPlayWithNoSongs() {
        MusicPlayer player = new MusicPlayer();
        player.turnOn();
        player.play();
        Assertions.assertFalse(player.isPlaying());
    }

    @Test
    public void testThatPauseStopsPlaybackButKeepsSongWhilePlayingSongB() {
        MusicPlayer player = playerWithSongs();
        player.next();
        player.play();
        player.pause();
        Assertions.assertFalse(player.isPlaying());
        Assertions.assertEquals("Song B", player.getCurrentSong());
    }

    @Test
    public void testThatStopCanStopsPlaybackAndResetsToFirstSong() {
        MusicPlayer player = playerWithSongs();
        player.next();
        player.play();
        player.stop();
        Assertions.assertFalse(player.isPlaying());
        Assertions.assertEquals("Song A", player.getCurrentSong());
    }

    @Test
    public void testThatNextMovesToNextSong() {
        MusicPlayer player = playerWithSongs();
        player.next();
        Assertions.assertEquals("Song B", player.getCurrentSong());
    }

    @Test
    public void testThatNextOnLastSongMovesYouBackToFirst() {
        MusicPlayer player = playerWithSongs();
        player.next();
        player.next();
        player.next();
        Assertions.assertEquals("Song A", player.getCurrentSong());
    }

    @Test
    public void testThatPreviousOnFirstSongWrapsToLast() {
        MusicPlayer player = playerWithSongs();
        player.previous();
        Assertions.assertEquals("Song C", player.getCurrentSong());
    }

    @Test
    public void testThatVolumeUpIncreasesVolumeBy1() {
        MusicPlayer player = playerWithSongs();
        player.volumeUp();
        Assertions.assertEquals(11, player.getVolume());
    }

    @Test
    public void testThatVolumeDownDecreasesVolumeBy1() {
        MusicPlayer player = playerWithSongs();
        player.volumeDown();
        Assertions.assertEquals(9, player.getVolume());
    }

    @Test
    public void testThatVolumeCannotExceed30() {
        MusicPlayer player = playerWithSongs();
        for (int i = 0; i < 100; i++) player.volumeUp();
        Assertions.assertEquals(30, player.getVolume());
    }

    @Test
    public void testThatVolumeCannotGoBelowZero() {
        MusicPlayer player = playerWithSongs();
        for (int i = 0; i < 100; i++) player.volumeDown();
        Assertions.assertEquals(0, player.getVolume());
    }




}
