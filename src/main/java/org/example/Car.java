package org.example;

public class Car {
    private Engine engine;
    private int speed = 0;

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void start(){
        engine.start();
    }

    public void stop(){
        while (speed > 0)
        {
            speed-=20;
            engine.decrease();
        }
        engine.stop();
    }

    public void accelerate(){
        if (speed < 200) {
            speed+=20;
        for (int i=0; i<20; i++)
            engine.increase();
    }}

    public void brake(){
        if (speed >0) {

            speed -= 20;
            for (int i = 0; i < 20; i++)
                engine.decrease();
        }
    }

    public int getSpeed(){
        return speed;
    }

}
