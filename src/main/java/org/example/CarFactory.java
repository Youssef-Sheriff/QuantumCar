package org.example;

public class CarFactory {
    public static Car createCar(EngineType engineType) {
        Car car = new Car();
        changeEngine(car, engineType);
        return car;
    }
    public static void changeEngine(Car car, EngineType engineType) {
        car.setEngine(createEngine(engineType));
    }

    private static Engine createEngine(EngineType engineType) {
        switch (engineType) {
            case GAS: return new GasEngine();
            case ELECTRIC: return new ElectricEngine();
            case HYBRID: return new HybridEngine();
            default:
                System.out.println("Unknown engine type");
                return null;
        }
    }

}
