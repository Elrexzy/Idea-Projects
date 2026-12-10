public class MP3Player {

        private boolean isOn = false;
        private boolean isPlaying = false;
        private boolean isMuted = false;

        private int volume = 50;

        private String[] songs;
        private int currentSongIndex = 0;


        public MP3Player(String[] songs) {
            this.songs = songs;
        }


        public void switchOn() {
            isOn = true;
        }


        public void switchOff() {
            isOn = false;
            isPlaying = false;
        }


        public void play() {
            if (!isOn || songs.length == 0) {
                return;
            }

            isPlaying = true;
        }


        public void pause() {
            if (!isOn) {
                return;
            }

            isPlaying = false;
        }


        public void nextSong() {
            if (!isOn || songs.length == 0) {
                return;
            }

            currentSongIndex++;

            if (currentSongIndex >= songs.length) {
                currentSongIndex = 0;
            }
        }


        public void previousSong() {
            if (!isOn || songs.length == 0) {
                return;
            }

            currentSongIndex--;

            if (currentSongIndex < 0) {
                currentSongIndex = songs.length - 1;
            }
        }


        public void increaseVolume() {
            if (!isOn) {
                return;
            }

            if (volume < 100) {
                volume++;
            }
        }


        public void decreaseVolume() {
            if (!isOn) {
                return;
            }

            if (volume > 0) {
                volume--;
            }
        }


        public void mute() {
            if (!isOn) {
                return;
            }

            isMuted = true;
        }


        public void unmute() {
            if (!isOn) {
                return;
            }

            isMuted = false;
        }


        public boolean isOn() {
            return isOn;
        }


        public boolean isPlaying() {
            return isPlaying;
        }


        public boolean isMuted() {
            return isMuted;
        }


        public int getVolume() {
            return volume;
        }


        public String getCurrentSong() {
            if (songs.length == 0) {
                return null;
            }

            return songs[currentSongIndex];
        }
    }

