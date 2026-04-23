package org.example;

public class GasEngine implements Engine {

    private int speed = 0;

    @Override
    public void start() {
        System.out.println("Gas Engine is started");
    }

    @Override
    public void stop() {
        System.out.println("Gas Engine is stopped");
    }

    @Override
    public void increase() {
        speed++;
        System.out.println("Gas speed: " + speed);
    }

    @Override
    public void decrease() {
        if (speed > 0) speed--;
        System.out.println("Gas speed: " + speed);
    }

    @Override
    public int getSpeed() {
        return speed;
    }

}
