public class AirConditioner {
    private boolean isOn;
    private int temperature = 16;
    public void turnOn() {
        isOn = true;
    }
    public void turnOff() {
        isOn = false;
    }

    public boolean isOn() {
        return isOn;
    }

    public int getTemperature() {
        return temperature;
    }



    public void setTemperature(int newTemperature) {
        if(isOn & newTemperature >= 16 && newTemperature <= 30 ) {
            temperature = newTemperature;
        }
    }

    public void increaseTemperature() {
        if (isOn && temperature < 30) {
            temperature++;
        }
    }

    public int decreaseTemperature() {
        if (isOn && temperature > 16) {
            temperature--;
        }
        return temperature;
    }

}
