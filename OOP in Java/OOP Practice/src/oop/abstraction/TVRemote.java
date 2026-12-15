package oop.abstraction;

public class TVRemote extends TV {
    @Override
    void turnOn(){
        System.out.println("TV Is Turn On");
    }
    @Override
    void turnOff(){
        System.out.println("TV is Turn Off");
    }
}
