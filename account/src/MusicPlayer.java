
    import java.util.ArrayList;
    public class MusicPlayer {

        public static final int MAX_VOLUME = 30;

        private final ArrayList<String> songs = new ArrayList<>();
        private boolean on;
        private boolean playing;
        private int currentIndex;
        private int volume = 10;

        public void turnOn() {
            on = true;
        }

        public void turnOff() {
            on = false;
            playing = false;
        }


        public boolean isOn() {
            return on;
        }

        public boolean isPlaying() {
            return playing;
        }

        public int getSongCount() {
            return songs.size();
        }

        public int getVolume() {
            return volume;
        }

        public String getCurrentSong() {
            if (getSongCount() == 0) return "null";
            return songs.get(currentIndex);
        }

        public void addSong(String title) {
            songs.add(title);
        }

        public void play() {
            if (on && getSongCount() != 0) {
                playing = true;
            }
        }

        public void pause() {
            playing = false;
        }

        public void stop() {
            playing = false;
            currentIndex = 0;
        }

        public void next() {
            if (on && !songs.isEmpty()) {

                currentIndex = currentIndex + 1;

                if (currentIndex >= songs.size()) {
                    currentIndex = 0;
                }
            }
        }

        public void previous() {

            if (on && getSongCount() != 0) {

                currentIndex = currentIndex - 1;

                if (currentIndex < 0) {
                    currentIndex = songs.size() - 1;
                }
            }
        }

        public void volumeUp() {
            if (on && volume < MAX_VOLUME) volume++;
        }


        public void volumeDown() {
            if (on && volume > 0) volume--;
        }





    }

