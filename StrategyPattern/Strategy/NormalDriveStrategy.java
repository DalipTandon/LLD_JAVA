package StrategyPattern.Strategy;

public class NormalDriveStrategy implements DriveStrategy{
    public void drive(){
        System.out.println("This is normal drive strategy");
    }
}
