public class Airconditioner{

        private boolean isOn;
        private int temperature = 17;

        public boolean isOn() {
        return isOn;
    }

        public boolean switchOn() {
            isOn = true;
            return isOn;
        }

        public boolean switchOff() {
            isOn = false;
            return isOn;
        }


        public int getTemperature() {
        return temperature;
         }

    public void increaseTemperature() {
            if (temperature < 30) {
                temperature++;
            }
        }

        public void decreaseTemperature() {
            if (temperature > 16) {
                temperature--;
            }
        }
}
