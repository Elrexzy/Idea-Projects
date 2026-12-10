public class Television {

    private boolean isOn = false;
    private int volume = 50;
    private int channel = 3;
    private boolean muted = false;

    public boolean switchOn() {
        isOn = true;
        return isOn;
    }

    public boolean switchOff() {
        isOn = false;
        return isOn;
    }

    public boolean isOn() {
        return isOn;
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

    public int getVolume() {
        return volume;
    }

    public void changeChannel() {
        if (!isOn) {
            return;
        }

        if (channel < 100) {
            channel++;
        }
    }

    public void decreaseChannel() {
        if (!isOn) {
            return;
        }

        if (channel > 1) {
            channel--;
        }
    }

    public int getChannel() {
        return channel;
    }

   
    public void mute() {
        if (!isOn) {
            return;
        }

        muted = true;
    }

    public void unmute() {
        if (!isOn) {
            return;
        }

        muted = false;
    }

    public boolean isMuted() {
        return muted;
    }
}