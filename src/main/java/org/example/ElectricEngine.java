package org.example;

public class ElectricEngine implements Engine{

    private int speed;

    @Override
    public void start() {
        System.out.println("Electric Engine start");
    }

    @Override
    public void stop() {
        System.out.println("Electric Engine stop");
    }

    @Override
    public void increase() {
        speed++;
        System.out.println("Electric Engine speed: " + speed);
    }

    @Override
    public void decrease() {
        if (speed > 0) speed--;
        System.out.println("Electric Engine speed: " + speed);
    }

    @Override
    public int getSpeed() {
        return speed;
    }

}
