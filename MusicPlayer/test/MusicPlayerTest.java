
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MusicPlayerTest {
    String[] songs = {"Song A", "Song B", "Song C"};


    @Test
    public void testPlayerInitiallyOff() {
        MP3Player player = new MP3Player(songs);

        assertFalse(player.isOn());
    }


    @Test
    public void testSwitchOn() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();

        assertTrue(player.isOn());
    }


    @Test
    public void testSwitchOff() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();
        player.switchOff();

        assertFalse(player.isOn());
    }


    @Test
    public void testPlayerInitiallyNotPlaying() {
        MP3Player player = new MP3Player(songs);

        assertFalse(player.isPlaying());
    }


    @Test
    public void testPlaySong() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();
        player.play();

        assertTrue(player.isPlaying());
    }


    @Test
    public void testCannotPlayWhenOff() {
        MP3Player player = new MP3Player(songs);

        player.play();

        assertFalse(player.isPlaying());
    }


    @Test
    public void testPauseSong() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();
        player.play();
        player.pause();

        assertFalse(player.isPlaying());
    }


    @Test
    public void testResumeSong() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();
        player.play();
        player.pause();
        player.play();

        assertTrue(player.isPlaying());
    }


    @Test
    public void testNextSong() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();
        player.nextSong();

        assertEquals("Song B", player.getCurrentSong());
    }


    @Test
    public void testNextSongReturnsToFirstSong() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();
        player.nextSong();
        player.nextSong();
        player.nextSong();

        assertEquals("Song A", player.getCurrentSong());
    }


    @Test
    public void testPreviousSong() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();
        player.nextSong();
        player.previousSong();

        assertEquals("Song A", player.getCurrentSong());
    }


    @Test
    public void testPreviousFromFirstSongReturnsToLastSong() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();
        player.previousSong();

        assertEquals("Song C", player.getCurrentSong());
    }


    @Test
    public void testCannotChangeSongWhenOff() {
        MP3Player player = new MP3Player(songs);

        player.nextSong();

        assertEquals("Song A", player.getCurrentSong());
    }


    @Test
    public void testInitialVolume() {
        MP3Player player = new MP3Player(songs);

        assertEquals(50, player.getVolume());
    }


    @Test
    public void testIncreaseVolume() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();
        player.increaseVolume();

        assertEquals(51, player.getVolume());
    }


    @Test
    public void testDecreaseVolume() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();
        player.decreaseVolume();

        assertEquals(49, player.getVolume());
    }


    @Test
    public void testVolumeCannotExceed100() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();

        for (int i = 0; i < 60; i++) {
            player.increaseVolume();
        }

        assertEquals(100, player.getVolume());
    }


    @Test
    public void testVolumeCannotGoBelowZero() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();

        for (int i = 0; i < 60; i++) {
            player.decreaseVolume();
        }

        assertEquals(0, player.getVolume());
    }


    @Test
    public void testMute() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();
        player.mute();

        assertTrue(player.isMuted());
    }


    @Test
    public void testUnmute() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();
        player.mute();
        player.unmute();

        assertFalse(player.isMuted());
    }


    @Test
    public void testCannotMuteWhenOff() {
        MP3Player player = new MP3Player(songs);

        player.mute();

        assertFalse(player.isMuted());
    }


    @Test
    public void testSwitchingOffStopsPlayback() {
        MP3Player player = new MP3Player(songs);

        player.switchOn();
        player.play();
        player.switchOff();

        assertFalse(player.isPlaying());
    }

}