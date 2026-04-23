package org.example;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hybrid car");
        Car car = CarFactory.createCar(EngineType.GAS);

        car.start();

        car.accelerate();
        car.accelerate();
        car.accelerate();
        System.out.println("-- car speed: " + car.getSpeed()+ " ---");
        car.brake();
        car.brake();
        System.out.println("-- car speed: " + car.getSpeed()+ " ---");
        // repkace engine
        CarFactory.changeEngine(car, EngineType.HYBRID);
        car.accelerate();
        car.accelerate();
        car.accelerate();
        System.out.println("-- car speed: " + car.getSpeed()+ " ---");

        car.stop();

        System.out.println();



    }
}