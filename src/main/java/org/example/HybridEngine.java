package org.example;

public class HybridEngine implements Engine {

    private int speed = 0;
    private Engine currentEngine;
    private GasEngine gasEngine =  new GasEngine();
    private ElectricEngine electricEngine = new ElectricEngine();

    @Override
    public void start() {
        currentEngine = electricEngine;
        currentEngine.start();
    }

    @Override
    public void stop() {
        speed = 0;
        currentEngine.stop();
        currentEngine = electricEngine;
        System.out.println("Hybrid Engine stopped");

    }

    @Override
    public void increase() {
        speed++;
        changeEnginifNeed();
        currentEngine.increase();
    }

    @Override
    public void decrease() {
        speed--;
        changeEnginifNeed();
        currentEngine.decrease();
    }

    @Override
    public int getSpeed() {
        return 0;
    }

    private void changeEnginifNeed(){
        if (speed < 50){
            if (currentEngine != electricEngine){
                gasEngine.stop();
                electricEngine.start();
                currentEngine = electricEngine;
            }
        }
        else{
            if (currentEngine != gasEngine){
                electricEngine.stop();
                gasEngine.start();
                currentEngine = gasEngine;
            }
        }
    }

}
