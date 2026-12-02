public class Bike {
    private boolean isOn;
    private int speed;

    public void turnOn() {
        isOn = true;
    }

    public boolean isOn() {
        return isOn;
    }

    public void turnOff() {
        isOn = false;
    }

    public int getSpeed() {
        return speed;
    }

    public int getGear() {
        if (speed <= 20) {
            return 1;
        }
        if (speed <= 30) {
            return 2;
        }
        if (speed <= 40) {
            return 3;
        }
        return 4;
    }

    public void accelerate() {
        if (isOn) {
            speed = speed + getGear();

        }
    }


    public void setSpeed(int newSpeed) {
        speed = newSpeed;
    }

    public void deccelerate() {
        if(isOn) {
            speed = speed - getGear();
        }
    }
}
