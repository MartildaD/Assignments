public class Television {
    public boolean isOn;
    private int volume;
    private int channel = 1;
    public void turnOn() {
        isOn = true;
    }


    public void turnoff() {
        isOn = false;
    }


    public void increaseVolume() {
        if (isOn && volume < 100) {
            volume++;
        }
    }

    public int getVolume() {
        return volume;

        }

    public void decreaseVolume() {
        if (isOn && volume < 0) {
            volume--;
        }
    }

    public int getChannel() {
        return channel;
    }

    public void nextChannel() {
        if (isOn && channel < 100) {
            channel++;
        }
    }

    public void setChannel(int newChannel) {
        if(isOn && newChannel >= 1 && newChannel <= 100) {
            channel = newChannel;
        }
    }

    public void previousChannel() {
        if (isOn && channel > 1){
            channel--;
        }
    }
}
