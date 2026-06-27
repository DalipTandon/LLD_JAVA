package StrategyPattern.Strategy;

public class OffRoadStrategy implements DriveStrategy{
    public void drive(){
        System.out.println("This is off road Functionality");
    }
}
